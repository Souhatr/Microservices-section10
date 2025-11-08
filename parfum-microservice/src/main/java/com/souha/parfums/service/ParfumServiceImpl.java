package com.souha.parfums.service;

import com.souha.parfums.dto.ParfumDto;
import com.souha.parfums.entities.Parfum;
import com.souha.parfums.repos.ParfumRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class ParfumServiceImpl  implements ParfumService {
    private ParfumRepository parfumRepository;
    @Override
    public ParfumDto getParfumById(Long id) {
        Parfum parfum =parfumRepository.findById(id).get();
        return new ParfumDto(parfum.getId(),
                parfum.getNomParfum());
    }
}
