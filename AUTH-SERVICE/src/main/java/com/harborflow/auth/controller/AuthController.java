package com.harborflow.auth.controller;

import com.harborflow.auth.entity.User;
import com.harborflow.auth.repository.UserRepository;
import com.harborflow.auth.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository repository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository repository,
            JwtUtil jwtUtil,
            PasswordEncoder passwordEncoder) {

this.repository = repository;
this.jwtUtil = jwtUtil;
this.passwordEncoder = passwordEncoder;
}
    @PostMapping("/register")
    public User register(@RequestBody User user) {

        if (repository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return repository.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User existingUser = repository
                .findByUsername(user.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!passwordEncoder.matches(
                user.getPassword(),
                existingUser.getPassword())) {

            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(
                existingUser.getUsername(),
                existingUser.getRole()
        );
    }
}