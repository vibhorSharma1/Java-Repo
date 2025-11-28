package com.example.EventManager.repository;

import com.example.EventManager.entity.EventMember;
import com.example.EventManager.entity.EventMemberID;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventMemberRepo extends JpaRepository<EventMember, EventMemberID> {

    List<EventMember> findByIdEventId(long eventId);
    List<EventMember> findByIdUserId(long userId);
}
