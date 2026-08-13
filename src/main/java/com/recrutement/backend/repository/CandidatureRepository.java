package com.recrutement.backend.repository;

import com.recrutement.backend.entity.Candidature;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidatureRepository extends JpaRepository<Candidature, Long> {

    boolean existsByCandidatIdAndOffreId(Long candidatId, Long offreId);

    List<Candidature> findByCandidatId(Long candidatId);

    List<Candidature> findByOffreRecruteurId(Long recruteurId);
}