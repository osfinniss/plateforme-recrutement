package com.recrutement.backend.dto;

public record OffreRequest(
        String titre,
        String description,
        String entreprise,
        String localisation,
        Long recruteurId
) {
}