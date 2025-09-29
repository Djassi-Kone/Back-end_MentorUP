package org.groupe11.lespetitsanges.DTO;

import lombok.Data;

@Data
public class BesoinDTO {
    private Long id;
    private String type;
    private Double montantEstimer;
    private boolean satisfait;
    private String description;
    private Long enfantId; // référence à l'enfant
}
