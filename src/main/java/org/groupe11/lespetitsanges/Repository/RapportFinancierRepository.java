package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.RapportFinancier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RapportFinancierRepository extends JpaRepository<RapportFinancier, Long> {
}
