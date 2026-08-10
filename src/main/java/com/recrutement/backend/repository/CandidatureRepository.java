package com.recrutement.backend.repository;

import com.recrutement.backend.entity.Candidature;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidatureRepository extends JpaRepository<Candidature, Long> {
    boolean existsByCandidatIdAndOffreId(Long candidatId, Long offreId);
}
