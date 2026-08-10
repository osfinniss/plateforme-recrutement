package com.recrutement.backend.service;

import com.recrutement.backend.dto.LoginRequest;
import com.recrutement.backend.dto.LoginResponse;
import com.recrutement.backend.entity.User;
import com.recrutement.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponse connexion(LoginRequest request) {

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() ->
                        new IllegalArgumentException("Email ou mot de passe incorrect")
                );

        if (!passwordEncoder.matches(
                request.motDePasse(),
                user.getMotDePasse()
        )) {
            throw new IllegalArgumentException(
                    "Email ou mot de passe incorrect"
            );
        }

        return new LoginResponse(
                user.getId(),
                user.getNom(),
                user.getPrenom(),
                user.getEmail(),
                user.getRole()
        );
    }
}