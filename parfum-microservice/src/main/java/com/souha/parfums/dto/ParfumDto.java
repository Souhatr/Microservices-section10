package com.souha.parfums.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParfumDto {
    private Long id;
    private String NomParfum;
    private String marqCode;
    private String marqName;
}
