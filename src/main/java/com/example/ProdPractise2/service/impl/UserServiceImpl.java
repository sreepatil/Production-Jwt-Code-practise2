package com.example.ProdPractise2.service.impl;

import com.example.ProdPractise2.dto.request.AuthRequest;
import com.example.ProdPractise2.dto.request.UserRequest;
import com.example.ProdPractise2.dto.response.AuthResponse;
import com.example.ProdPractise2.dto.response.UserResponse;
import com.example.ProdPractise2.entity.User;
import com.example.ProdPractise2.enums.Role;
import com.example.ProdPractise2.exception.UserAlreadyExistsException;
import com.example.ProdPractise2.jwt.JwtSevice;
import com.example.ProdPractise2.repository.UserRepository;
import com.example.ProdPractise2.security.UserPrinciple;
import com.example.ProdPractise2.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtSevice jwtSevice;


    @Override
    public UserResponse register(UserRequest userRequest) {
        if (userRepository.existsByUsername(userRequest.username())){
            throw new UserAlreadyExistsException("Username "+ userRequest.username()+" Already Exists");
        }

        User user = User.builder()
                .username(userRequest.username())
                .password(passwordEncoder.encode(userRequest.password()))
                .role(Role.USER)
                .build();

        User savedUser = userRepository.save(user);

        return new UserResponse(savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getRole().name());
    }

    @Override
    public AuthResponse login(AuthRequest authRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.username(), authRequest.password()));

        UserPrinciple userPrinciple = (UserPrinciple) authentication.getPrincipal();

        String token = jwtSevice.generateToken(userPrinciple.getUsername(), userPrinciple.getRole());

        return new AuthResponse(token, "Bearer");
    }


}
