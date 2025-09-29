package org.groupe11.lespetitsanges.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RapportFinancier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Parrain parrain;

    @ElementCollection
    private List<String> paiement;

    @ElementCollection
    private List<String> depenses;
    private LocalDate annee;
    private LocalDate dateCreation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Parrain getParrain() {
        return parrain;
    }

    public void setParrain(Parrain parrain) {
        this.parrain = parrain;
    }

    public List<String> getPaiement() {
        return paiement;
    }

    public void setPaiement(List<String> paiement) {
        this.paiement = paiement;
    }

    public List<String> getDepenses() {
        return depenses;
    }

    public void setDepenses(List<String> depenses) {
        this.depenses = depenses;
    }

    public LocalDate getAnnee() {
        return annee;
    }

    public void setAnnee(LocalDate annee) {
        this.annee = annee;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }
}

