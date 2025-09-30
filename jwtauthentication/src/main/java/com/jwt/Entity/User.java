package com.jwt.Entity;

import java.time.Instant;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;

    @Column(name = "userEmail")
    private String userName;

    private String password;

    private String role;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @ElementCollection
    private List<Integer> sentEmailIds;


}
