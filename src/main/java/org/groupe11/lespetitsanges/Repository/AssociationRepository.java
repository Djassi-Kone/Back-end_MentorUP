package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Association;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssociationRepository extends JpaRepository<Association, Long> {
}
