package org.groupe11.lespetitsanges.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.groupe11.lespetitsanges.Enums.TypeBesoin;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Besoin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private TypeBesoin type;
    private Double montantEstimer;
    private boolean satisfait;
    private String description;

    @ManyToOne
    private Enfant enfant;

    @OneToMany(mappedBy = "besoin", cascade = CascadeType.ALL)
    private List<BesoinEnfant> enfantsBeneficiaires;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TypeBesoin getType() {
        return type;
    }

    public void setType(TypeBesoin type) {
        this.type = type;
    }

    public List<BesoinEnfant> getEnfantsBeneficiaires() {
        return enfantsBeneficiaires;
    }

    public void setEnfantsBeneficiaires(List<BesoinEnfant> enfantsBeneficiaires) {
        this.enfantsBeneficiaires = enfantsBeneficiaires;
    }

    public Double getMontantEstimer() {
        return montantEstimer;
    }

    public void setMontantEstimer(Double montant) {
        this.montantEstimer = montant;
    }

    public boolean isSatisfait() {
        return satisfait;
    }

    public void setSatisfait(boolean satisfait) {
        this.satisfait = satisfait;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Enfant getEnfant() {
        return enfant;
    }

    public void setEnfant(Enfant enfant) {
        this.enfant = enfant;
    }
}

