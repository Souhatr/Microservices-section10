package com.souha.marque.service;

import com.souha.marque.dto.MarqueDto;
import com.souha.marque.entities.Marque;
import com.souha.marque.repos.MarqueRepositry;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@AllArgsConstructor
@Service
public class MarqueServiceImpl implements MarqueService {

    private MarqueRepositry marqueRepository;

    @Override
    public MarqueDto getMarqueByCode(String Code) {
        Marque marq=marqueRepository.findByMarqCode(Code);
        MarqueDto marqueDto=new MarqueDto(
                marq.getId(),
                marq.getMarqName(),
                marq.getMarqCode()
        );
        return marqueDto;
    }
}
