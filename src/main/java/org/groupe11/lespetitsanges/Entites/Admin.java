package org.groupe11.lespetitsanges.Entites;

import jakarta.persistence.*;
import lombok.*;
import org.groupe11.lespetitsanges.Entites.Utilisateur;

import java.util.List;

@Entity
@DiscriminatorValue("ADMIN")
@Data
@NoArgsConstructor
@AllArgsConstructor
@PrimaryKeyJoinColumn(name = "Id_Admin")
public class Admin extends Utilisateur {

    @OneToMany(mappedBy = "admin")
    private List<Utilisateur> utilisateursGeres;
}
