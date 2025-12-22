package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@RestController
@RequestMapping("/api")
public class UserRestController {

    private final UserRepository repo;

    public UserRestController(UserRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/users")
    public String addUser(@RequestBody User user) {
        repo.save(user);
        return "User created";
    }
}

