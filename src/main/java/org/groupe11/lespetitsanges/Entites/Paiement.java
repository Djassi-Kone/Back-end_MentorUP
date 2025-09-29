package org.groupe11.lespetitsanges.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean confirmationParent;

    @ManyToOne
    private Parrain parrain;

    @ManyToOne
    private Enfant enfant;

    private LocalDateTime datePaiement;
    private Double montant;

    @OneToOne(mappedBy = "paiement", cascade = CascadeType.ALL)
    private Recu recu;

    @ElementCollection
    private List<String> repartition;

    @OneToMany(mappedBy = "paiement")
    private List<PayDepense> payDepenses;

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

    public Enfant getEnfant() {
        return enfant;
    }

    public void setEnfant(Enfant enfant) {
        this.enfant = enfant;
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

    public List<PayDepense> getPayDepenses() {
        return payDepenses;
    }

    public void setPayDepenses(List<PayDepense> payDepenses) {
        this.payDepenses = payDepenses;
    }

    public boolean isConfirmationParent() {
        return confirmationParent;
    }

    public void setConfirmationParent(boolean confirmationParent) {
        this.confirmationParent = confirmationParent;
    }

    public Recu getRecu() {
        return recu;
    }

    public void setRecu(Recu recu) {
        this.recu = recu;
    }
}

