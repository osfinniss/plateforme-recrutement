package com.recrutement.backend.controller;

import com.recrutement.backend.dto.CandidatureRequest;
import com.recrutement.backend.dto.CandidatureResponse;
import com.recrutement.backend.service.CandidatureService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidatures")
public class CandidatureController {

    private final CandidatureService candidatureService;

    public CandidatureController(CandidatureService candidatureService) {
        this.candidatureService = candidatureService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CandidatureResponse creerCandidature(
            @RequestBody CandidatureRequest request
    ) {
        return candidatureService.creerCandidature(request);
    }

    @GetMapping
    public List<CandidatureResponse> recupererToutesLesCandidatures() {
        return candidatureService.recupererToutesLesCandidatures();
    }

    @GetMapping("/candidat/{candidatId}")
    public List<CandidatureResponse> recupererCandidaturesDuCandidat(
            @PathVariable Long candidatId
    ) {
        return candidatureService.recupererCandidaturesDuCandidat(candidatId);
    }

    @GetMapping("/recruteur/{recruteurId}")
    public List<CandidatureResponse> recupererCandidaturesDuRecruteur(
            @PathVariable Long recruteurId
    ) {
        return candidatureService.recupererCandidaturesDuRecruteur(recruteurId);
    }

}