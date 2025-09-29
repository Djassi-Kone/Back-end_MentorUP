package org.groupe11.lespetitsanges.Controllers;

import org.groupe11.lespetitsanges.DTO.PaiementDTO;
import org.groupe11.lespetitsanges.Entites.*;
import org.groupe11.lespetitsanges.Services.ParrainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/parrain")
public class ParrainController {

    @Autowired
    private ParrainService parrainService;

    public ParrainController(ParrainService parrainService) {
        this.parrainService = parrainService;
    }

    // Parrainer un enfant
    @PostMapping("/parrainer-enfant")
    public ResponseEntity<ParrainEnfant> parrainerEnfant(@RequestParam Long parrainId,
                                                         @RequestParam Long enfantId) {
        ParrainEnfant relation = parrainService.parrainerEnfant(parrainId, enfantId);
        return ResponseEntity.ok(relation);
    }

    // Confirmer un parrainage
    @PutMapping("/parrainages/{id}/confirmer")
    public ResponseEntity<ParrainEnfant> confirmerParrainage(@PathVariable Long id) {
        return ResponseEntity.ok(parrainService.confirmerParrainage(id));
    }

    // Annuler un parrainage
    @DeleteMapping("/parrainages/{id}/annuler")
    public ResponseEntity<Void> annulerParrainage(@PathVariable Long id) {
        parrainService.annulerParrainage(id);
        return ResponseEntity.noContent().build();
    }

    // Faire un versement
    @PostMapping("/versement")
    public ResponseEntity<Paiement> faireVersement(@RequestBody PaiementDTO paiementDTO) {
        // S'assurer que la date de paiement est définie si non fournie
        if (paiementDTO.getDatePaiement() == null) {
            paiementDTO.setDatePaiement(LocalDateTime.now());
        }

        Paiement paiement = parrainService.faireVersement(
                paiementDTO.getParrainId(),
                paiementDTO.getEnfantId(),
                paiementDTO.getMontant()
        );

        return ResponseEntity.ok(paiement);
    }

    // Consulter ses versements
    @GetMapping("/{parrainId}/versements")
    public ResponseEntity<List<Paiement>> getVersements(@PathVariable Long parrainId) {
        return ResponseEntity.ok(parrainService.getVersementsByParrain(parrainId));
    }

    // Consulter ses dépenses
    @GetMapping("/{parrainId}/depenses")
    public ResponseEntity<List<Depense>> getDepenses(@PathVariable Long parrainId) {
        return ResponseEntity.ok(parrainService.getDepensesByParrain(parrainId));
    }

    // Consulter ses élèves parrainés
    @GetMapping("/{parrainId}/enfants")
    public ResponseEntity<List<Enfant>> getEnfantsParraines(@PathVariable Long parrainId) {
        return ResponseEntity.ok(parrainService.getEnfantsParraines(parrainId));
    }
}
