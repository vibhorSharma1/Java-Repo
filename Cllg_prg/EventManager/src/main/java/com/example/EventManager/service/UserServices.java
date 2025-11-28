package com.example.EventManager.service;

import com.example.EventManager.entity.UserEntity;
import com.example.EventManager.exception.UserNotFoundException;
import com.example.EventManager.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class UserServices {
    @Autowired
    private UserRepo userRepo;

    private static final Logger logger = LoggerFactory.getLogger(UserServices.class);

    public List<UserEntity> getAllUser() {
        logger.info("Fetching all users");
        return userRepo.findAll();
    }

    @Transactional
    public UserEntity createUser(UserEntity user) {
        logger.info("Creating user with email: {}", user.getUserEmail());
        return userRepo.save(user);
    }

    public UserEntity getUserById(Long id) {
        logger.info("Fetching user by id: {}", id);
        return userRepo.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    public UserEntity getUserByEmail(String userEmail) {
        logger.info("Fetching user by email: {}", userEmail);
        return userRepo.findByuserEmail(userEmail);
    }

    @Transactional
    public UserEntity updateUser(long id, UserEntity details) {
        logger.info("Updating user with id: {}", id);
        UserEntity user = getUserById(id);
        user.setUserName(details.getUserName());
        user.setUserEmail(details.getUserEmail());
        user.setUserAddress(details.getUserAddress());
        user.setUserOccupation(details.getUserOccupation());
        user.setUserRole(details.getUserRole());
        return userRepo.save(user);
    }

    @Transactional
    public void deleteUser(long id) {
        logger.info("Deleting user with id: {}", id);
        UserEntity user = getUserById(id);
        userRepo.delete(user);
        logger.info("User with id: {} has been deleted", id);
    }
}