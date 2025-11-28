package com.example.EventManager.controller;

import com.example.EventManager.entity.Events;
import com.example.EventManager.entity.Role;
import com.example.EventManager.repository.EventRepo;
import com.example.EventManager.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/event")
public class EventController {
    @Autowired
    private EventService eventService;

    @Autowired
    private TokenProvider tokenProvider;

    @Autowired
    private EventRepo eventRepo;

    @GetMapping("/events")
    public List<Events> getAllEvents(@RequestHeader("Authorization") String token){
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        return eventService.getAllEvents(token);
    }

    @PostMapping("/createEvent")
    public ResponseEntity<Events> createEvent(@RequestHeader("Authorization") String token, @RequestBody Events event) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        // Extract user ID from the token
        long userId = tokenProvider.extractUserId(token);
        // Call the service method to create the event
        return ResponseEntity.ok(eventService.createEvent(userId, event));
    }


    @GetMapping("/event{id}")
    public ResponseEntity<Events> getEventById(@RequestHeader("Authorization") String token, @PathVariable Long id) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        // Extract user ID from the token
        long userId = tokenProvider.extractUserId(token);
        // Call the service method to get the event by ID
        Events event = eventService.getEventById(userId, id);
        return ResponseEntity.ok(event);
    }


    @GetMapping("updateEvent{id}")
    public ResponseEntity<Events> upadteEvent(@RequestHeader("Authorization") String token,@PathVariable Long id,@RequestBody Events event){
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        return ResponseEntity.ok(eventService.updateEvent(id,event,token));
    }

    @DeleteMapping("delete{id}")
    public ResponseEntity<Void> deleteEvent(@RequestHeader("Authorization") String token,@PathVariable long id){
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        eventService.deleteEvent(id,token);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/inviteCode{id}")
    public String generateInviteLink(@RequestHeader("Authorization") String token,@PathVariable long id){
        if(token.startsWith("Bearer ")){
            token=token.substring(7);
        }

        long userId=tokenProvider.extractUserId(token);
        Events events=eventService.getEventById(userId,id);
        return "http://127.0.0.1:5500/InvitePage/invite.html?C="+events.getInviteCode();
    }

    @GetMapping("/events{inviteCode}")
    public ResponseEntity<Optional<Events>> getEventByInviteCode( @PathVariable String inviteCode) {


        Optional<Events> event = eventRepo.findByInviteCode(inviteCode);
        return ResponseEntity.ok(event);
    }

    @PostMapping("/{inviteCode}/join/{role}")
    public ResponseEntity<Void> addEventMember(@RequestHeader("Authorization") String token,
                                               @PathVariable String inviteCode,
                                               @PathVariable Role role) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        long userId = tokenProvider.extractUserId(token);
        Optional<Events> events = eventRepo.findByInviteCode(inviteCode);
        if (events.isPresent()) {
            long eventId = events.get().getEventId();
            eventService.addMemberToEvent(eventId, userId, role);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}
