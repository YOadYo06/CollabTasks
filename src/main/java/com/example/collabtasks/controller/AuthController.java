package com.example.collabtasks.controller;

import com.example.collabtasks.dto.JwtResponse;
import com.example.collabtasks.dto.LoginRequest;
import com.example.collabtasks.dto.RegisterRequest;
import com.example.collabtasks.model.User;
import com.example.collabtasks.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.collabtasks.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    UserService userService;
    @Autowired
    AuthenticationManager authManager;
    @Autowired
    JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req){
        return ResponseEntity.ok(userService.register(req));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req){
        authManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.getEmail(),req.getPassword())
        );
        String token = jwtUtil.generateToken(req.getEmail());

        return ResponseEntity.ok(new JwtResponse(token));
    }
}
