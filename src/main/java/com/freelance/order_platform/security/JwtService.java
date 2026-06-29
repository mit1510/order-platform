package com.freelance.order_platform.security;

import com.freelance.order_platform.entity.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {


    private final String secret =
            "my-super-secret-key-my-super-secret-key";


    public String generateToken(User user){


        return Jwts.builder()

                .subject(user.getUsername())

                .claim(
                        "role",
                        user.getRole()
                )

                .issuedAt(new Date())

                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 86400000
                        ))

                .signWith(
                        Keys.hmacShaKeyFor(
                                secret.getBytes()
                        ))

                .compact();

    }

}