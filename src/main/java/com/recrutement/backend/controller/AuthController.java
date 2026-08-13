package com.recrutement.backend.controller;

import com.recrutement.backend.dto.LoginRequest;
import com.recrutement.backend.dto.LoginResponse;
import com.recrutement.backend.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse connexion(
            @RequestBody LoginRequest request
    ) {
        return authService.connexion(request);
    }
}