package com.freelance.order_platform.controller;

import com.freelance.order_platform.dto.LoginRequest;
import com.freelance.order_platform.dto.RegisterRequest;
import com.freelance.order_platform.entity.User;
import com.freelance.order_platform.repository.UserRepository;
import com.freelance.order_platform.security.JwtService;
import com.freelance.order_platform.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {


    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwt;
    private final UserService userService;

    public AuthController(UserRepository repo, PasswordEncoder encoder, JwtService jwt, UserService userService) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwt = jwt;
        this.userService = userService;
    }


    @PostMapping("/register")
    public User register(
            @RequestBody RegisterRequest req){

        return userService.register(req);

    }



    @PostMapping("/login")
    public Map<String,String> login(
            @RequestBody LoginRequest req){


        User user =
                repo.findByUsername(
                                req.getUsername()
                        )
                        .orElseThrow();


        if(!encoder.matches(
                req.getPassword(),
                user.getPassword()
        )){
            throw new RuntimeException(
                    "Invalid password"
            );
        }


        String token =
                jwt.generateToken(user);


        return Map.of(
                "token",
                token
        );

    }

}
