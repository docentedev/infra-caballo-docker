package com.duocuc.mscaballo.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record HorseRequest(
        @NotBlank String name,
        String description,
        LocalDate bornDate,
        Double weight,
        @NotNull Long typeId
) {}
