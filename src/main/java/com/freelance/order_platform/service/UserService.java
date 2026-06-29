package com.freelance.order_platform.service;

import com.freelance.order_platform.dto.RegisterRequest;
import com.freelance.order_platform.entity.User;
import com.freelance.order_platform.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;


    public UserService(
            UserRepository repo,
            PasswordEncoder encoder){
        this.repo=repo;
        this.encoder=encoder;
    }


    public User register(RegisterRequest request){

        User user=new User();

        user.setUsername(request.getUsername());
        user.setPassword(
                encoder.encode(request.getPassword())
        );
        user.setRole("USER");

        return repo.save(user);
    }

}
