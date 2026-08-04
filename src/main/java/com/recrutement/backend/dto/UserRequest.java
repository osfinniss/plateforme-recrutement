package com.recrutement.backend.dto;

import com.recrutement.backend.entity.Role;

public record UserRequest(
        String nom,
        String prenom,
        String email,
        String motDePasse,
        Role role
) {
}