package com.recrutement.backend.service;

import com.recrutement.backend.dto.CandidatureRequest;
import com.recrutement.backend.dto.CandidatureResponse;
import com.recrutement.backend.entity.Candidature;
import com.recrutement.backend.entity.Offre;
import com.recrutement.backend.entity.Role;
import com.recrutement.backend.entity.User;
import com.recrutement.backend.repository.CandidatureRepository;
import com.recrutement.backend.repository.OffreRepository;
import com.recrutement.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidatureService {

    private final CandidatureRepository candidatureRepository;
    private final UserRepository userRepository;
    private final OffreRepository offreRepository;

    public CandidatureService(
            CandidatureRepository candidatureRepository,
            UserRepository userRepository,
            OffreRepository offreRepository
    ) {
        this.candidatureRepository = candidatureRepository;
        this.userRepository = userRepository;
        this.offreRepository = offreRepository;
    }

    public CandidatureResponse creerCandidature(CandidatureRequest request) {

        User candidat = userRepository.findById(request.candidatId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Candidat introuvable")
                );

        if (candidat.getRole() != Role.CANDIDAT) {
            throw new IllegalArgumentException(
                    "Seul un candidat peut postuler à une offre"
            );
        }

        Offre offre = offreRepository.findById(request.offreId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Offre introuvable")
                );

        if (candidatureRepository.existsByCandidatIdAndOffreId(
                request.candidatId(),
                request.offreId()
        )) {
            throw new IllegalArgumentException(
                    "Vous avez déjà postulé à cette offre"
            );
        }

        Candidature candidature = Candidature.builder()
                .candidat(candidat)
                .offre(offre)
                .build();

        Candidature candidatureEnregistree =
                candidatureRepository.save(candidature);

        return convertirEnResponse(candidatureEnregistree);
    }

    public List<CandidatureResponse> recupererToutesLesCandidatures() {
        return candidatureRepository.findAll()
                .stream()
                .map(this::convertirEnResponse)
                .toList();
    }

    private CandidatureResponse convertirEnResponse(Candidature candidature) {
        return new CandidatureResponse(
                candidature.getId(),
                candidature.getCandidat().getId(),
                candidature.getOffre().getId(),
                candidature.getStatut(),
                candidature.getDateCandidature()
        );
    }
}