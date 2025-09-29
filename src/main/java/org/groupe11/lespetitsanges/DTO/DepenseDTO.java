package org.groupe11.lespetitsanges.DTO;

import lombok.Data;

import java.time.LocalDate;

@Data
public class DepenseDTO {
    private Long id;
    private String description;
    private Double montant;
    private LocalDate dateDepense;
    private String type; // Enum sous forme de String
}
