package com.example.EventManager.entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "eventId")
public class Events {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long eventId;
    private String eventName;
    private String eventDescription;
    private LocalDateTime dateTime;
    private String eventLocation;

    @Column(unique = true)
    private String inviteCode;

    @PrePersist
    public void generateInviteCode(){
        if(inviteCode==null || inviteCode.isEmpty()){
            this.inviteCode=UUID.randomUUID().toString();
        }
    }

    public String getInviteCode(){
        return inviteCode;
    }

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "userID")
    private UserEntity user;

    @OneToMany(mappedBy = "events")
    private List<EventMember> eventMembers;

    public List<EventMember> getEventMembers() {
        return eventMembers;
    }

    public void setEventMembers(List<EventMember> eventMembers) {
        this.eventMembers = eventMembers;
    }

    // Getters and Setters
    public long getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getEventDescription() {
        return eventDescription;
    }

    public void setEventDescription(String eventDescription) {
        this.eventDescription = eventDescription;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getEventLocation() {
        return eventLocation;
    }

    public void setEventLocation(String eventLocation) {
        this.eventLocation = eventLocation;
    }

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public Events() {}
    public Events(long id) {
        this.eventId = id;
    }
}
