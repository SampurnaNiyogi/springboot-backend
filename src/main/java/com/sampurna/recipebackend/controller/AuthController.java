package com.sampurna.recipebackend.controller;

import com.sampurna.recipebackend.dto.LoginRequest;
import com.sampurna.recipebackend.dto.LoginResponse;
import com.sampurna.recipebackend.security.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest loginRequest) {
        String username = loginRequest.getUsername();
        String token = jwtUtil.generateToken(username);
        // return ResponseEntity.ok(new LoginResponse(token));
        return new ResponseEntity<>(new LoginResponse(token), HttpStatus.OK);
    }
}
