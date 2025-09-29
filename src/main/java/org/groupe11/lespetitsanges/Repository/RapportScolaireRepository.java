package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.RapportScolaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RapportScolaireRepository extends JpaRepository<RapportScolaire, Long> {

    List<RapportScolaire> findByEnfantId(Long id);
}
