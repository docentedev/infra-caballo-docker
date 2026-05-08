package com.duocuc.msjinete.client.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.duocuc.msjinete.client.CaballoClient;
import com.duocuc.msjinete.dto.HorseResponse;

@Component
public class CaballoClientImpl implements CaballoClient {

    private final RestClient restClient;

    public CaballoClientImpl(@Value("${caballo.service.url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @Override
    public HorseResponse findById(Long id) {
        return restClient.get()
                .uri("/caballos/{id}", id)
                .retrieve()
                .body(HorseResponse.class);
    }
}
