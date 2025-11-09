package com.souha.parfums.service;

import com.souha.parfums.dto.MarqueDto;
import com.souha.parfums.dto.ParfumDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:8090", value = "MARQUE")
@FeignClient(name = "MARQUE")
public interface APIClient {
    @GetMapping("api/marques/{marque-code}")
    MarqueDto getMarqByCode(@PathVariable("marque-code")
                               String marqueCode
    );
}
