package com.recrutement.backend.dto;

import java.time.LocalDateTime;

public record OffreResponse(
        Long id,
        String titre,
        String description,
        String entreprise,
        String localisation,
        LocalDateTime dateCreation,
        Long recruteurId
) {
}