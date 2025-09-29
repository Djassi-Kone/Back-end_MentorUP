package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Demande;
import org.groupe11.lespetitsanges.Enums.StatutDemande;
import org.groupe11.lespetitsanges.Enums.TypeDemande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DemandeRepository extends JpaRepository<Demande, Long> {
    List<Demande> findByStatut(StatutDemande statut);
    List<Demande> findByType(TypeDemande type);
}

