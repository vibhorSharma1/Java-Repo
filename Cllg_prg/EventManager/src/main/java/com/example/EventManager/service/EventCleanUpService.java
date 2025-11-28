package com.example.EventManager.service;

import com.example.EventManager.repository.EventRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EventCleanUpService {
    @Autowired
    private EventRepo eventRepo;

    @Scheduled(fixedRate = 3600000)
    public void deleteExpiredEvent(){
        LocalDateTime now=LocalDateTime.now();
        eventRepo.deleteExpiredEvent(now);
        System.out.println("Expired Event Deleted at "+now);
    }
}
