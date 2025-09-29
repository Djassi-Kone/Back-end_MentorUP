package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.PayDepense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PayDepenseRepository extends JpaRepository<PayDepense, Long> {
}

