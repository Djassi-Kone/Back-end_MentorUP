package org.groupe11.lespetitsanges.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.groupe11.lespetitsanges.Enums.TypeDemande;
import org.groupe11.lespetitsanges.Enums.StatutDemande;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Demande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private Double montant;

    @Enumerated(EnumType.STRING)
    private TypeDemande type;

    @Enumerated(EnumType.STRING)
    private StatutDemande statut;

    private LocalDateTime dateDemande = LocalDateTime.now();
    private LocalDateTime dateValidation;

    // Une demande peut concerner plusieurs enfants
    @ManyToMany
    @JoinTable(
            name = "demande_enfant",
            joinColumns = @JoinColumn(name = "demande_id"),
            inverseJoinColumns = @JoinColumn(name = "enfant_id")
    )
    private List<Enfant> enfants;

    // Une association peut créer plusieurs demandes
    @ManyToOne
    @JoinColumn(name = "association_id")
    private Association association;

    // Un parrain peut recevoir plusieurs demandes
    @ManyToOne
    @JoinColumn(name = "parrain_id")
    private Parrain parrain;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public TypeDemande getType() {
        return type;
    }

    public void setType(TypeDemande type) {
        this.type = type;
    }

    public StatutDemande getStatut() {
        return statut;
    }

    public void setStatut(StatutDemande statut) {
        this.statut = statut;
    }

    public LocalDateTime getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDateTime dateDemande) {
        this.dateDemande = dateDemande;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public List<Enfant> getEnfants() {
        return enfants;
    }

    public void setEnfants(List<Enfant> enfants) {
        this.enfants = enfants;
    }

    public Association getAssociation() {
        return association;
    }

    public void setAssociation(Association association) {
        this.association = association;
    }

    public Parrain getParrain() {
        return parrain;
    }

    public void setParrain(Parrain parrain) {
        this.parrain = parrain;
    }
}
