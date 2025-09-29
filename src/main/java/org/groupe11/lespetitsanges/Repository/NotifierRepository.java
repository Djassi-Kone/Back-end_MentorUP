package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Notifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotifierRepository extends JpaRepository<Notifier, Long> {
}
