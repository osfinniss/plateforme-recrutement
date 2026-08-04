package com.recrutement.backend.dto;

import com.recrutement.backend.entity.Role;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String nom,
        String prenom,
        String email,
        Role role,
        LocalDateTime dateCreation
) {
}