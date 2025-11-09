package com.souha.parfums.restControllers;

import com.souha.parfums.dto.APIResponseDto;
import com.souha.parfums.dto.ParfumDto;
import com.souha.parfums.service.ParfumService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/parfums")
@AllArgsConstructor
public class ParfumController {
    private ParfumService parfumService;

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getParfumById(@PathVariable("id") Long id){
        return new ResponseEntity<APIResponseDto>(parfumService.getParfumById(id), HttpStatus.OK);
    }
}
