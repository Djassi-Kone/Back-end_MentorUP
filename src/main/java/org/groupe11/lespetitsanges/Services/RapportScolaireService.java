package org.groupe11.lespetitsanges.Services;

import org.groupe11.lespetitsanges.Entites.RapportScolaire;
import org.groupe11.lespetitsanges.Repository.RapportScolaireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RapportScolaireService {

    @Autowired
    private RapportScolaireRepository repository;
    @Autowired
    private PdfService pdfService;

    public RapportScolaireService(RapportScolaireRepository repository, PdfService pdfService) {
        this.repository = repository;
        this.pdfService = pdfService;
    }

    // Création d'un rapport
    public RapportScolaire create(RapportScolaire rapport) {
        return repository.save(rapport);
    }

    // Liste de tous les rapports
    public List<RapportScolaire> getAll() {
        return repository.findAll();
    }

    // Récupérer un rapport par ID
    public Optional<RapportScolaire> getById(Long id) {
        return repository.findById(id);
    }

    // Supprimer un rapport
    public void delete(Long id) {
        repository.deleteById(id);
    }

    // Générer le PDF d'un rapport
    public byte[] generatePdf(Long id) {
        RapportScolaire rapport = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rapport non trouvé"));
        return pdfService.generateRapportScolairePdf(rapport);
    }
}
