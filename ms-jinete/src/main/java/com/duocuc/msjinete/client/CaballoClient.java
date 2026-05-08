package com.duocuc.msjinete.client;

import com.duocuc.msjinete.dto.HorseResponse;

public interface CaballoClient {

    HorseResponse findById(Long id);
}
