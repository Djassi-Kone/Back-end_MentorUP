package org.groupe11.lespetitsanges.Services;

import org.groupe11.lespetitsanges.Entites.Depense;
import org.groupe11.lespetitsanges.Repository.DepenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepenseService {

    @Autowired
    private DepenseRepository depenseRepository;

    public DepenseService(DepenseRepository depenseRepository) {
        this.depenseRepository = depenseRepository;
    }

    // Créer
    public Depense createDepense(Depense depense) {
        return depenseRepository.save(depense);
    }

    // Lire toutes les dépenses
    public List<Depense> getAllDepenses() {
        return depenseRepository.findAll();
    }

    // Lire par id
    public Depense getDepenseById(Long id) {
        return depenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dépense non trouvée"));
    }

    //  Mettre à jour
    public Depense updateDepense(Long id, Depense depenseDetails) {
        Depense depense = getDepenseById(id);
        depense.setDescription(depenseDetails.getDescription());
        depense.setMontant(depenseDetails.getMontant());
        depense.setDateDepense(depenseDetails.getDateDepense());
        depense.setType(depenseDetails.getType());
        return depenseRepository.save(depense);
    }

    // Supprimer
    public void deleteDepense(Long id) {
        Depense depense = getDepenseById(id);
        depenseRepository.delete(depense);
    }
}
