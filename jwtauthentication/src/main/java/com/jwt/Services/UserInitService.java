package com.jwt.Services;

import com.jwt.Entity.User;
import com.jwt.Repository.UserRepo;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class UserInitService {

    @Autowired
    private UserRepo userRepo;

    @PostConstruct
    public void initUser() {
        User u = new User();
        u.setUserName("Shubham");
        u.setPassword("Shubham123");
        u.setRole("Admin");
        u.setCreatedAt(Instant.now());

        userRepo.save(u);
        System.out.println("Init user saved!");
    }
}
