package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Enfant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnfantRepository extends JpaRepository<Enfant, Long> {
    @Query("SELECT pe.enfant FROM ParrainEnfant pe WHERE pe.parrain.id = :parrainId AND pe.confirmer = true")
    List<Enfant> findEnfantsByParrain(Long parrainId);
    // Enfants actifs
    List<Enfant> findByActifTrue();

    // Enfants inactifs
    List<Enfant> findByActifFalse();

    // Enfants parrainés (ont au moins 1 parrainage)
    @Query("SELECT e FROM Enfant e WHERE e.parrains IS NOT EMPTY")
    List<Enfant> findEnfantsParraines();

    // Enfants non parrainés (n'ont aucun parrainage)
    @Query("SELECT e FROM Enfant e WHERE e.parrains IS EMPTY")
    List<Enfant> findEnfantsNonParraines();

    // Recherche par association
    List<Enfant> findByAssociationId(Long associationId);

    // Recherche par parent
    List<Enfant> findByParentId(Long parentId);

    // Recherche par niveau d’étude
    List<Enfant> findByNiveauEtude(String niveauEtude);

    // Recherche par sexe
    List<Enfant> findBySexe(String sexe);


}
