package org.groupe11.lespetitsanges.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("ASSOCIATION")
@PrimaryKeyJoinColumn(name = "Id_Association")
public class Association extends Utilisateur {


    @OneToMany(mappedBy = "association")
    private List<Enfant> enfants;

    //Une association peut créer plusieurs demandes
    @OneToMany(mappedBy = "association")
    private List<Demande> demandes;

    public List<Enfant> getEnfants() {
        return enfants;
    }

    public void setEnfants(List<Enfant> enfants) {
        this.enfants = enfants;
    }

    public List<Demande> getDemandes() {
        return demandes;
    }

    public void setDemandes(List<Demande> demandes) {
        this.demandes = demandes;
    }
}

