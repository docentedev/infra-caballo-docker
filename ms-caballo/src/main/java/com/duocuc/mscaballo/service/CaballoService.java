package com.duocuc.mscaballo.service;

import com.duocuc.mscaballo.dto.HorseRequest;
import com.duocuc.mscaballo.dto.HorseResponse;

public interface CaballoService {

    HorseResponse save(HorseRequest request);

    HorseResponse findById(Long id);
}
