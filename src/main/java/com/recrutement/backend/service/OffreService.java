package com.recrutement.backend.service;

import com.recrutement.backend.dto.OffreRequest;
import com.recrutement.backend.dto.OffreResponse;
import com.recrutement.backend.entity.Offre;
import com.recrutement.backend.entity.User;
import com.recrutement.backend.repository.OffreRepository;
import com.recrutement.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.recrutement.backend.entity.Role;

import java.util.List;

@Service
public class OffreService {

    private final OffreRepository offreRepository;
    private final UserRepository userRepository;

    public OffreService(OffreRepository offreRepository,
                        UserRepository userRepository) {
        this.offreRepository = offreRepository;
        this.userRepository = userRepository;
    }

    public OffreResponse creerOffre(OffreRequest request) {

        User recruteur = userRepository.findById(request.recruteurId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Recruteur introuvable")
                );

        // Vérification du rôle
        if (recruteur.getRole() != Role.RECRUTEUR) {
            throw new IllegalArgumentException(
                    "Seul un recruteur peut créer une offre"
            );
        }

        Offre offre = Offre.builder()
                .titre(request.titre())
                .description(request.description())
                .entreprise(request.entreprise())
                .localisation(request.localisation())
                .recruteur(recruteur)
                .build();

        Offre offreEnregistree = offreRepository.save(offre);

        return convertirEnResponse(offreEnregistree);
    }

    public List<OffreResponse> recupererToutesLesOffres() {
        return offreRepository.findAll()
                .stream()
                .map(this::convertirEnResponse)
                .toList();
    }

    private OffreResponse convertirEnResponse(Offre offre) {
        return new OffreResponse(
                offre.getId(),
                offre.getTitre(),
                offre.getDescription(),
                offre.getEntreprise(),
                offre.getLocalisation(),
                offre.getDateCreation(),
                offre.getRecruteur().getId()
        );
    }
}