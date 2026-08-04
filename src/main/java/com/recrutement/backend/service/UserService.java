package com.recrutement.backend.service;

import com.recrutement.backend.dto.UserRequest;
import com.recrutement.backend.dto.UserResponse;
import com.recrutement.backend.entity.User;
import com.recrutement.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserResponse> recupererTousLesUtilisateurs() {
        return userRepository.findAll()
                .stream()
                .map(this::convertirEnResponse)
                .toList();
    }

    public UserResponse creerUtilisateur(UserRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Un utilisateur existe déjà avec cet email");
        }

        User user = User.builder()
                .nom(request.nom())
                .prenom(request.prenom())
                .email(request.email())
                .motDePasse(passwordEncoder.encode(request.motDePasse()))
                .role(request.role())
                .build();

        User utilisateurEnregistre = userRepository.save(user);

        return convertirEnResponse(utilisateurEnregistre);
    }

    private UserResponse convertirEnResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getNom(),
                user.getPrenom(),
                user.getEmail(),
                user.getRole(),
                user.getDateCreation()
        );
    }
}