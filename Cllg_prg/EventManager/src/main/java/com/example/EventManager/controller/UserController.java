package com.example.EventManager.controller;

import com.example.EventManager.entity.UserEntity;
import com.example.EventManager.repository.UserRepo;
import com.example.EventManager.service.UserServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private TokenProvider tokenProvider;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserServices userServices;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private AuthenticationManager authenticateManager;

    @GetMapping("/allUser")
    public List<UserEntity> getAllUser() {
        return userServices.getAllUser();
    }

    @PostMapping("/signUp")
    public ResponseEntity createUser(@RequestBody UserEntity user) {
        logger.info("SignUp request received for email: {}", user.getUserEmail());

        String encodedPassword=passwordEncoder.encode(user.getPassword());
        user.setUserPassword(encodedPassword);
        user.setUserRole("USER");
        userServices.createUser(user);
        return ResponseEntity.ok("User Successfully Created");
    }

    @GetMapping("/error")
    public String errorPg() {
        return "Error occurred!";
    }

    @PutMapping("/update")
    public UserEntity updateUser(@RequestHeader("Authorization") String token, @RequestBody UserEntity details) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        // Extract user ID from the token
        long userId = tokenProvider.extractUserId(token);
        // Call the service method to update the user
        UserEntity user=userServices.updateUser(userId, details);
        return user;
    }


    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body("Unauthorized request!");
        }

        String email = authentication.getName();
        UserEntity user = userRepo.findByuserEmail(email);

        if (user == null) {
            return ResponseEntity.status(404).body("User not found!");
        }

        userRepo.delete(user);
        logger.info("User deleted: {}", email);
        return ResponseEntity.ok("Your account has been deleted successfully.");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam("username") String username, @RequestParam("password") String password) {
        logger.info("Login request received for username: {}", username);

        UserEntity user = userRepo.findByuserEmail(username);
        String token="";
        if (user == null) {
            logger.error("User not found for username: {}", username);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not found");
        }

        logger.info("Stored encoded password: {}", user.getPassword());
        logger.info("Entered password: {}", password);

        Authentication authentication;
        try {
            authentication = authenticateManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
            token=tokenProvider.createToken(authentication);

        } catch (Exception e) {
            logger.error("Authentication failed: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Incorrect Password");
        }

        SecurityContextHolder.getContext().setAuthentication(authentication);
        return ResponseEntity.ok(token);
    }



    @GetMapping("/profile")
    public UserEntity getProfile(@RequestHeader("Authorization") String token) {
        logger.info("Received token: {}", token);

        // Remove Bearer prefix if present
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        long id;
        try {
            id = tokenProvider.extractUserId(token);
            logger.info("/profile m return value: {}", id);
        } catch (Exception e) {
            logger.error("Error extracting user ID from token: ", e);
            throw new RuntimeException("Invalid token", e);
        }

        UserEntity user = userRepo.findByuserId(id);
        if (user == null) {
            logger.error("User not found with ID: {}", id);
            throw new RuntimeException("User not found");
        }

        logger.info("User fetched from database: {}", user);
        return user;
    }


}