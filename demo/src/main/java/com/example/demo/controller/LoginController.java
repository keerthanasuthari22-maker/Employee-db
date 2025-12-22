package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.repository.UserRepository;

@Controller
public class LoginController {

    private final UserRepository userRepo;

    public LoginController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    // 1️⃣ Show login page
    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    // 2️⃣ Process login and go to MENU
    @PostMapping("/login")
    public String processLogin(@RequestParam String username,
                               @RequestParam String password,
                               Model model) {

        if (userRepo.findByUsernameAndPassword(username, password) != null) {
            // ✅ AFTER LOGIN → MENU PAGE
            return "menu";
        }

        // login failed
        model.addAttribute("error", "Invalid username or password");
        return "login";
    }
}