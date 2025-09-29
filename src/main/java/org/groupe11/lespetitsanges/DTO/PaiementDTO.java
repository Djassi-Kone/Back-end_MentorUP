package org.groupe11.lespetitsanges.DTO;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class PaiementDTO {
    private Long id;
    private Long parrainId;
    private Long enfantId;
    private LocalDateTime datePaiement;
    private Double montant;
    private List<String> repartition;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getParrainId() {
        return parrainId;
    }

    public void setParrainId(Long parrainId) {
        this.parrainId = parrainId;
    }

    public Long getEnfantId() {
        return enfantId;
    }

    public void setEnfantId(Long enfantId) {
        this.enfantId = enfantId;
    }

    public LocalDateTime getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDateTime datePaiement) {
        this.datePaiement = datePaiement;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public List<String> getRepartition() {
        return repartition;
    }

    public void setRepartition(List<String> repartition) {
        this.repartition = repartition;
    }
}
