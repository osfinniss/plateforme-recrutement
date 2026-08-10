package com.recrutement.backend.dto;

public record LoginRequest(
        String email,
        String motDePasse
) {
}