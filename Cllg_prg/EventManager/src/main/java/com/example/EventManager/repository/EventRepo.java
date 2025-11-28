package com.example.EventManager.repository;

import com.example.EventManager.entity.Events;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface EventRepo extends JpaRepository<Events,Long> {
   List<Events> findByUser_UserId(long userId);

   @Modifying
   @Transactional
   @Query("DELETE FROM Events e WHERE e.dateTime < :now")
   void deleteExpiredEvent(LocalDateTime now);

   Optional<Events> findByInviteCode(String inviteCode);
}
