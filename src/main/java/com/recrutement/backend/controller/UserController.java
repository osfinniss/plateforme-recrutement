package com.recrutement.backend.controller;

import com.recrutement.backend.dto.UserRequest;
import com.recrutement.backend.dto.UserResponse;
import com.recrutement.backend.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponse> recupererTousLesUtilisateurs() {
        return userService.recupererTousLesUtilisateurs();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse creerUtilisateur(@RequestBody UserRequest request) {
        return userService.creerUtilisateur(request);
    }
}