package com.jobtracker.controller;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobtracker.dto.RegisterRequest;
import com.jobtracker.dto.UserResponse;
import com.jobtracker.entity.User;
import com.jobtracker.service.UserService;
import com.jobtracker.dto.LoginRequest;
import com.jobtracker.dto.AuthResponse;
import com.jobtracker.security.JwtService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final JwtService jwtService;
    
    public UserController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterRequest request) {
        User saved = userService.register(request);
        UserResponse response = new UserResponse(
                saved.getId(), saved.getName(), saved.getEmail(), saved.getCreatedAt());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


@PostMapping("/login")
public ResponseEntity<AuthResponse> login(
        @RequestBody LoginRequest request) {

    User user = userService.login(request);

    UserResponse userResponse = new UserResponse(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getCreatedAt()
    );

    String token = jwtService.generateToken(user.getEmail());

    AuthResponse authResponse = new AuthResponse(
            token,
            userResponse
    );

    return ResponseEntity.ok(authResponse);
}
}