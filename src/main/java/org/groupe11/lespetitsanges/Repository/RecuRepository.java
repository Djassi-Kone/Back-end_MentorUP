package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Recu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecuRepository  extends JpaRepository<Recu, Long> {
}
