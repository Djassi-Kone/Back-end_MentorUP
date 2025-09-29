package org.groupe11.lespetitsanges.DTO;

import java.util.List;

public class AssociationDTO extends UtilisateursDTO {
    private List<Long> enfants;

    public List<Long> getEnfants() {
        return enfants;
    }

    public void setEnfants(List<Long> enfants) {
        this.enfants = enfants;
    }
}
