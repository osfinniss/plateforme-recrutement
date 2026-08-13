package com.recrutement.backend.controller;

import com.recrutement.backend.dto.OffreRequest;
import com.recrutement.backend.dto.OffreResponse;
import com.recrutement.backend.service.OffreService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/offres")
@CrossOrigin(origins = "http://localhost:5173")
public class OffreController {

    private final OffreService offreService;

    public OffreController(OffreService offreService) {
        this.offreService = offreService;
    }

    @GetMapping
    public List<OffreResponse> recupererToutesLesOffres() {
        return offreService.recupererToutesLesOffres();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OffreResponse creerOffre(@RequestBody OffreRequest request) {
        return offreService.creerOffre(request);
    }
}