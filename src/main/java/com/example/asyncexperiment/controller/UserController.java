package com.example.asyncexperiment.controller;

import com.example.asyncexperiment.repository.entity.UserDetailsEntity;
import com.example.asyncexperiment.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ExecutionException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;

    private final PasswordEncoder passwordEncoder;

    @GetMapping("/user")
    public String getUser() throws ExecutionException, InterruptedException {
        return userService.getUser().get();
    }


    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserDetailsEntity userDetails) {
        userDetails.setPassword(passwordEncoder.encode(userDetails.getPassword()));
        userService.save(userDetails);
        return ResponseEntity.accepted().body("User created successfully");
    }

}
