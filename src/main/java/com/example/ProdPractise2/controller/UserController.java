package com.example.ProdPractise2.controller;

import com.example.ProdPractise2.dto.request.AuthRequest;
import com.example.ProdPractise2.dto.request.UserRequest;
import com.example.ProdPractise2.dto.response.AuthResponse;
import com.example.ProdPractise2.dto.response.UserResponse;
import com.example.ProdPractise2.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/public")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRequest userRequest){
        UserResponse response = userService.register(userRequest);

        return ResponseEntity.status(201).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest authRequest){
        AuthResponse response = userService.login(authRequest);

        return ResponseEntity.status(200).body(response);
    }
}
