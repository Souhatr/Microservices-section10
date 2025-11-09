package com.souha.parfums.service;

import com.souha.parfums.dto.APIResponseDto;
import com.souha.parfums.dto.ParfumDto;

public interface ParfumService {
    APIResponseDto getParfumById(Long id);
}
