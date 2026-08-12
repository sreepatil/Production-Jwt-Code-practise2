package com.example.ProdPractise2.service;


import com.example.ProdPractise2.dto.request.AuthRequest;
import com.example.ProdPractise2.dto.request.UserRequest;
import com.example.ProdPractise2.dto.response.AuthResponse;
import com.example.ProdPractise2.dto.response.UserResponse;


public interface UserService {

    UserResponse register(UserRequest userRequest);

    AuthResponse login(AuthRequest authRequest);
}
