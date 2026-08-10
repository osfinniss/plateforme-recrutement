package com.recrutement.backend.dto;

import java.time.LocalDateTime;

public record CandidatureResponse(
        Long id,
        Long candidatId,
        Long offreId,
        String statut,
        LocalDateTime dateCandidature
) {
}