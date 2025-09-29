package org.groupe11.lespetitsanges.DTO;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class RapportFinancierDTO {
    private Long id;
    private Long parrainId;
    private List<String> paiement;
    private List<String> depenses;
    private LocalDate annee;
    private LocalDate dateCreation;
}
