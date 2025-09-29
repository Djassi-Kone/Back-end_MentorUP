package org.groupe11.lespetitsanges.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DiscriminatorOptions;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("PARRAIN")
@PrimaryKeyJoinColumn(name = "Id_Parrain")
public class Parrain extends Utilisateur {

    private String pays;

    @OneToMany(mappedBy = "parrain")
    private List<ParrainEnfant> parrainages;

    @OneToMany(mappedBy = "parrain")
    private List<RapportFinancier> rapportFinancier;

    //Un parrain peut recevoir plusieurs demandes
    @OneToMany(mappedBy = "parrain")
    private List<Demande> demandes;

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public List<ParrainEnfant> getParrainages() {
        return parrainages;
    }

    public void setParrainages(List<ParrainEnfant> parrainages) {
        this.parrainages = parrainages;
    }
}

