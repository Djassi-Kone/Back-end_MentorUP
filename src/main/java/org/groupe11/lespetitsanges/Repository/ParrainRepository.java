package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Parrain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParrainRepository extends JpaRepository<Parrain, Long> {
}
