package org.groupe11.lespetitsanges.Services;

import org.groupe11.lespetitsanges.Entites.Besoin;
import org.groupe11.lespetitsanges.Repository.BesoinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BesoinService {

    @Autowired
    private BesoinRepository besoinRepository;

    public BesoinService(BesoinRepository besoinRepository) {
        this.besoinRepository = besoinRepository;
    }

    // Créer
    public Besoin createBesoin(Besoin besoin) {
        return besoinRepository.save(besoin);
    }

    // Lire toutes les besoins
    public List<Besoin> getAllBesoins() {
        return besoinRepository.findAll();
    }

    // Lire par id
    public Besoin getBesoinById(Long id) {
        return besoinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Besoin non trouvé"));
    }

    // Mettre à jour
    public Besoin updateBesoin(Long id, Besoin besoinDetails) {
        Besoin besoin = getBesoinById(id);
        besoin.setType(besoinDetails.getType());
        besoin.setMontantEstimer(besoinDetails.getMontantEstimer());
        besoin.setSatisfait(besoinDetails.isSatisfait());
        besoin.setDescription(besoinDetails.getDescription());
        return besoinRepository.save(besoin);
    }

    // Supprimer
    public void deleteBesoin(Long id) {
        Besoin besoin = getBesoinById(id);
        besoinRepository.delete(besoin);
    }
}
