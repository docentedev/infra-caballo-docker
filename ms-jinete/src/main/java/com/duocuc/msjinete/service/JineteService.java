package com.duocuc.msjinete.service;

import java.util.List;

import com.duocuc.msjinete.dto.JineteDetailResponse;
import com.duocuc.msjinete.dto.JineteRequest;
import com.duocuc.msjinete.dto.JineteResponse;

public interface JineteService {

    JineteResponse save(JineteRequest request);

    List<JineteResponse> findAll();

    JineteDetailResponse findById(Long id);
}
