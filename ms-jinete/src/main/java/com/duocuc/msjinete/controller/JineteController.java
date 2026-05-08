package com.duocuc.msjinete.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.duocuc.msjinete.dto.JineteDetailResponse;
import com.duocuc.msjinete.dto.JineteRequest;
import com.duocuc.msjinete.dto.JineteResponse;
import com.duocuc.msjinete.service.JineteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/jinetes")
public class JineteController {

    private final JineteService jineteService;

    public JineteController(JineteService jineteService) {
        this.jineteService = jineteService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JineteResponse create(@RequestBody @Valid JineteRequest request) {
        return jineteService.save(request);
    }

    @GetMapping
    public List<JineteResponse> findAll() {
        return jineteService.findAll();
    }

    @GetMapping("/{id}")
    public JineteDetailResponse findById(@PathVariable Long id) {
        return jineteService.findById(id);
    }
}
