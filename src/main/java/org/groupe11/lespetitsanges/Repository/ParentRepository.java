package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParentRepository extends JpaRepository<Parent, Long> {
}
