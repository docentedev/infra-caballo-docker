package com.duocuc.mscaballo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.duocuc.mscaballo.dto.HorseRequest;
import com.duocuc.mscaballo.dto.HorseResponse;
import com.duocuc.mscaballo.service.CaballoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/caballos")
public class CaballoController {

    private final CaballoService caballoService;

    public CaballoController(CaballoService caballoService) {
        this.caballoService = caballoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HorseResponse create(@RequestBody @Valid HorseRequest request) {
        return caballoService.save(request);
    }

    @GetMapping("/{id}")
    public HorseResponse findById(@PathVariable Long id) {
        return caballoService.findById(id);
    }
}
