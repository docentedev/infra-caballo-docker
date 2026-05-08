package com.duocuc.msjinete.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.duocuc.msjinete.dto.HorseResponse;
import com.duocuc.msjinete.dto.JineteDetailResponse;
import com.duocuc.msjinete.dto.JineteRequest;
import com.duocuc.msjinete.dto.JineteResponse;
import com.duocuc.msjinete.entity.Jinete;
import com.duocuc.msjinete.repository.JineteRepository;
import com.duocuc.msjinete.service.CaballoService;
import com.duocuc.msjinete.service.JineteService;

@Service
public class JineteServiceImpl implements JineteService {

    private final JineteRepository jineteRepository;
    private final CaballoService caballoService;

    public JineteServiceImpl(JineteRepository jineteRepository, CaballoService caballoService) {
        this.jineteRepository = jineteRepository;
        this.caballoService = caballoService;
    }

    @Override
    public JineteResponse save(JineteRequest request) {
        Jinete jinete = new Jinete();
        jinete.setName(request.name());
        jinete.setCaballoId(request.caballoId());
        jinete.setCarrerasGanadas(request.carrerasGanadas() != null ? request.carrerasGanadas() : 0);
        return toResponse(jineteRepository.save(jinete));
    }

    @Override
    public List<JineteResponse> findAll() {
        return jineteRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public JineteDetailResponse findById(Long id) {
        Jinete jinete = jineteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jinete not found: " + id));
        HorseResponse caballo = caballoService.findById(jinete.getCaballoId());
        return new JineteDetailResponse(
                jinete.getId(),
                jinete.getName(),
                caballo,
                jinete.getCarrerasGanadas()
        );
    }

    private JineteResponse toResponse(Jinete jinete) {
        return new JineteResponse(
                jinete.getId(),
                jinete.getName(),
                jinete.getCaballoId(),
                jinete.getCarrerasGanadas()
        );
    }
}
