package com.duocuc.mscaballo.dto;

import java.time.LocalDate;

public record HorseResponse(
        Long id,
        String name,
        String description,
        LocalDate bornDate,
        Double weight,
        Long typeId,
        String typeName
) {}
