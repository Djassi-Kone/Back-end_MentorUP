package org.groupe11.lespetitsanges.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NotificationDTO {
    private Long id;
    private String titre;
    private String message;
    private LocalDateTime dateEnvoi;
    private String statut; // Enum
    private String type;   // Enum
}
