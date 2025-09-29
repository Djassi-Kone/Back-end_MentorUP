package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Depense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepenseRepository  extends JpaRepository<Depense, Long> {
    // récupérer les dépenses liées aux versements du parrain
    @Query("SELECT DISTINCT d FROM Depense d " +
            "JOIN d.payDepenses pd " +
            "JOIN pd.paiement p " +
            "WHERE p.parrain.id = :parrainId")
    List<Depense> findDepensesByParrain(Long parrainId);
}
