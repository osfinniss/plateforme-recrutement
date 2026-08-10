package com.recrutement.backend.dto;

import com.recrutement.backend.entity.Role;

public record LoginResponse(
        Long id,
        String nom,
        String prenom,
        String email,
        Role role
) {
}