package com.example.EventManager.controller;

import com.example.EventManager.entity.UserEntity;
import com.example.EventManager.repository.UserRepo;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Date;

@Component
public class TokenProvider {
    private final UserRepo userRepo;
    private final SecretKey secretKey;
    private final int jwtExpirationMs;

    @Autowired
    public TokenProvider(UserRepo userRepo, @Value("${jwt.secret}") String jwtSecret, @Value("${jwt.expiration}") int jwtExpirationMs) {
        this.userRepo = userRepo;
        this.jwtExpirationMs = jwtExpirationMs;

        // Directly use the plain secret key
        this.secretKey = new SecretKeySpec(jwtSecret.getBytes(), "HmacSHA512");
    }

    public String createToken(Authentication authentication) {
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        UserEntity user = userRepo.findByuserEmail(userDetails.getUsername());
        long id = user.getUserId();
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationMs);

        return Jwts.builder()
                .setSubject(String.valueOf(id))
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.HS512, secretKey)
                .compact();
    }

    public boolean validateToken(String token, String userName) {
        try {
            Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Claims extractClaims(String token) {
        return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody();
    }

    public long extractUserId(String token) {
        System.out.println("Token ye mila"+token);
        Claims claims = extractClaims(token);
        System.out.println("Token se claim mil gya");
        System.out.println(Long.parseLong(claims.getSubject()));
        return Long.parseLong(claims.getSubject());
    }
}
