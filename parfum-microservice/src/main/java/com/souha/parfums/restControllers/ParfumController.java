package com.souha.parfums.restControllers;

import com.souha.parfums.config.Configuration;
import com.souha.parfums.dto.APIResponseDto;
import com.souha.parfums.dto.ParfumDto;
import com.souha.parfums.service.ParfumService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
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
    @Autowired
    Configuration configuration;
    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getParfumById(@PathVariable("id") Long id){
        return new ResponseEntity<APIResponseDto>(parfumService.getParfumById(id), HttpStatus.OK);
    }
    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(configuration.getName()+" "+configuration.getEmail() );
    }
}
