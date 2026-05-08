package com.duocuc.mscaballo.service.impl;

import org.springframework.stereotype.Service;

import com.duocuc.mscaballo.dto.HorseRequest;
import com.duocuc.mscaballo.dto.HorseResponse;
import com.duocuc.mscaballo.entity.Horse;
import com.duocuc.mscaballo.entity.Type;
import com.duocuc.mscaballo.repository.HorseRepository;
import com.duocuc.mscaballo.repository.TypeRepository;
import com.duocuc.mscaballo.service.CaballoService;

@Service
public class CaballoServiceImpl implements CaballoService {

    private final HorseRepository horseRepository;
    private final TypeRepository typeRepository;

    public CaballoServiceImpl(HorseRepository horseRepository, TypeRepository typeRepository) {
        this.horseRepository = horseRepository;
        this.typeRepository = typeRepository;
    }

    @Override
    public HorseResponse save(HorseRequest request) {
        Type type = typeRepository.findById(request.typeId())
                .orElseThrow(() -> new RuntimeException("Type not found: " + request.typeId()));

        Horse horse = new Horse();
        horse.setName(request.name());
        horse.setDescription(request.description());
        horse.setBornDate(request.bornDate());
        horse.setWeight(request.weight());
        horse.setType(type);

        return toResponse(horseRepository.save(horse));
    }

    @Override
    public HorseResponse findById(Long id) {
        Horse horse = horseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Horse not found: " + id));
        return toResponse(horse);
    }

    private HorseResponse toResponse(Horse horse) {
        return new HorseResponse(
                horse.getId(),
                horse.getName(),
                horse.getDescription(),
                horse.getBornDate(),
                horse.getWeight(),
                horse.getType().getId(),
                horse.getType().getName()
        );
    }
}
