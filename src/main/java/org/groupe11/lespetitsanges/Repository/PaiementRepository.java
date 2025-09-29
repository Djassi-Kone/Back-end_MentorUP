package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    List<Paiement> findByParrainId(Long parrainId);
    Optional<Paiement> findById(Long Id);
    List<Paiement> findByEnfantId(Long enfantId);
}
