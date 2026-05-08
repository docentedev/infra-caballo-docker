package com.duocuc.msjinete.dto;

public record JineteDetailResponse(
        Long id,
        String name,
        HorseResponse caballo,
        Integer carrerasGanadas
) {}
