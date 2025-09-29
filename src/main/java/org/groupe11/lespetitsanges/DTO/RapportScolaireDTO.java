package org.groupe11.lespetitsanges.DTO;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RapportScolaireDTO {
    private Long id;
    private Long enfantId;
    private String trimestre;
    private LocalDate annee;
    private int absence;
    private String remarque;
    private String niveauAnnee;
    private Double moyenneGeneral;
    private String photoEnfant;
    private LocalDate dateCreation;
}
