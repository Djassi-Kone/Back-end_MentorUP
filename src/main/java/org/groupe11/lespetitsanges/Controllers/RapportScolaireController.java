package org.groupe11.lespetitsanges.Controllers;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.Entites.RapportScolaire;
import org.groupe11.lespetitsanges.Services.PdfService;
import org.groupe11.lespetitsanges.Services.RapportScolaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rapports-scolaires")
@RequiredArgsConstructor
public class RapportScolaireController {

    @Autowired
    private RapportScolaireService service;
    @Autowired
    private PdfService pdfService;

    // Création d'un rapport
    @PostMapping
    public ResponseEntity<RapportScolaire> create(@RequestBody RapportScolaire rapport) {
        return ResponseEntity.ok(service.create(rapport));
    }

    // Liste de tous les rapports
    @GetMapping
    public ResponseEntity<List<RapportScolaire>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // Récupérer un rapport par ID
    @GetMapping("/{id}")
    public ResponseEntity<RapportScolaire> getById(@PathVariable Long id) {
        return ResponseEntity.of(service.getById(id));
    }

    // Supprimer un rapport
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Télécharger le PDF d'un rapport
    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable Long id) {
        byte[] pdf = service.generatePdf(id);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=rapport-scolaire-" + id + ".pdf")
                .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
