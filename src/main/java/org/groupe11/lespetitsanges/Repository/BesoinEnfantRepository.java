package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.BesoinEnfant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BesoinEnfantRepository extends JpaRepository<BesoinEnfant, Long> {
}
