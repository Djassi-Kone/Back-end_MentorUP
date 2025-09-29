package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.ParrainEnfant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParrainEnfantRepository extends JpaRepository<ParrainEnfant, Long> {
}
