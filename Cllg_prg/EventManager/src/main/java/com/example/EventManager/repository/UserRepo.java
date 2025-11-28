package com.example.EventManager.repository;

import com.example.EventManager.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<UserEntity,Long> {
    UserEntity findByuserEmail(String user_email);
    UserEntity findByuserId(long userId);
}
