package com.example.EventManager.service;

import com.example.EventManager.controller.TokenProvider;
import com.example.EventManager.entity.*;
import com.example.EventManager.repository.EventMemberRepo;
import com.example.EventManager.repository.EventRepo;
import com.example.EventManager.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventService {

    @Autowired
    private EventRepo eventRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private TokenProvider tokenProvider;

    @Autowired
    private EventMemberRepo eventMemberRepo;

    private static final Logger logger = LoggerFactory.getLogger(EventService.class);

    public List<Events> getAllEvents(String token) {
        long userId=tokenProvider.extractUserId(token);

        List<Events> adminEvents=eventRepo.findByUser_UserId(userId);
        List<EventMember> memberEvents=eventMemberRepo.findByIdUserId(userId);
        // Extract events from memberEvents
        List<Events> eventsAsMember = memberEvents.stream()
                .map(EventMember::getEvents)
                .distinct()
                .collect(Collectors.toList());

        // Combine both lists, remove duplicates if any
        List<Events> allEvents = new ArrayList<>(adminEvents);
        allEvents.addAll(eventsAsMember.stream()
                .filter(event -> !adminEvents.contains(event))
                .collect(Collectors.toList()));

        return allEvents;
    }

    @Transactional
    public Events createEvent(long userId, Events event) {
        logger.info("Creating event for user with ID: {}", userId);
        UserEntity user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        event.setUser(user); // Associate the event with the user
        return eventRepo.save(event);
    }


    @Transactional
    public Events getEventById(long userId, long eventId) {
        logger.info("Fetching event by id: {}", eventId);
        Events event = eventRepo.findById(eventId).orElseThrow(() -> new RuntimeException("Event not found"));
        // Fetch event members
        List<EventMember> eventMembers = eventMemberRepo.findByIdEventId(eventId);
        event.setEventMembers(eventMembers);

        // Ensure the user is authorized to view the event (admin or member)
        boolean isAuthorized = event.getUser().getUserId() == userId ||
                event.getEventMembers().stream()
                        .anyMatch(member -> member.getUser().getUserId() == userId);

        if (!isAuthorized) {
            throw new RuntimeException("User not authorized to view this event");
        }


        return event;
    }



    @Transactional
    public Events updateEvent(Long id, Events eventDetails,String token) {
        logger.info("Updating event with id: {}", id);
        long userId=tokenProvider.extractUserId(token);
        Events event = getEventById(userId,id);
        event.setEventName(eventDetails.getEventName());
        event.setEventDescription(eventDetails.getEventDescription());
        event.setDateTime(eventDetails.getDateTime());
        event.setEventLocation(eventDetails.getEventLocation());
        return eventRepo.save(event);
    }

    @Transactional
    public void deleteEvent(long id,String token) {
        logger.info("Deleting event with id: {}", id);
        long userId=tokenProvider.extractUserId(token);
        Events event = getEventById(userId,id);
        eventRepo.delete(event);
    }

    public void addMemberToEvent(Long eventId, long userId, Role role){
        EventMember eventMember=new EventMember();
        eventMember.setId(new EventMemberID(eventId,userId));
        eventMember.setEvents(new Events(eventId));
        eventMember.setUser(new UserEntity(userId));
        eventMember.setRole(role);

        eventMemberRepo.save(eventMember);
    }

    public List<EventMember> getEventMembers(long eventId){
        return eventMemberRepo.findByIdEventId(eventId);
    }

}
