package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.LienInscriptionParent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.groupe11.lespetitsanges.Entites.Enfant;

import java.util.Optional;

public interface LienInscriptionParentRepository extends JpaRepository<LienInscriptionParent, Long> {

    Optional<LienInscriptionParent> findByLienInscription(String generatelien);

    Optional<LienInscriptionParent> findByEnfantAndUtiliserFalse(Enfant enfant);
}

