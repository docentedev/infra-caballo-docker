package com.duocuc.msjinete.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record JineteRequest(
        @NotBlank String name,
        @NotNull Long caballoId,
        Integer carrerasGanadas
) {}
