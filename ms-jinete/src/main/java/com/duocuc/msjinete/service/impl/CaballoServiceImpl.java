package com.duocuc.msjinete.service.impl;

import org.springframework.stereotype.Service;

import com.duocuc.msjinete.client.CaballoClient;
import com.duocuc.msjinete.dto.HorseResponse;
import com.duocuc.msjinete.service.CaballoService;

@Service
public class CaballoServiceImpl implements CaballoService {

    private final CaballoClient caballoClient;

    public CaballoServiceImpl(CaballoClient caballoClient) {
        this.caballoClient = caballoClient;
    }

    @Override
    public HorseResponse findById(Long id) {
        return caballoClient.findById(id);
    }
}
