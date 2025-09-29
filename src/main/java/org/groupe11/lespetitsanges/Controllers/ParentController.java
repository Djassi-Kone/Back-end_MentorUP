package org.groupe11.lespetitsanges.Controllers;

import org.groupe11.lespetitsanges.Entites.*;
import org.groupe11.lespetitsanges.Services.ParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/parent")
public class ParentController {

    @Autowired
    private ParentService parentService;

    public ParentController(ParentService parentService) {
        this.parentService = parentService;
    }

    // Profil
    @GetMapping("/{parentId}/profil")
    public ResponseEntity<Parent> getProfil(@PathVariable Long parentId) {
        return ResponseEntity.ok(parentService.getProfil(parentId));
    }

    @PutMapping("/{parentId}/profil")
    public ResponseEntity<Parent> modifierProfil(
            @PathVariable Long parentId,
            @RequestPart("data") Parent modif,
            @RequestPart(value = "photo", required = false) MultipartFile photo
    ) throws IOException {
        return ResponseEntity.ok(parentService.modifierProfil(parentId, modif, photo));
    }

    // Infos enfant
    @GetMapping("/{parentId}/enfant")
    public ResponseEntity<Enfant> getEnfant(@PathVariable Long parentId) {
        return ResponseEntity.ok(parentService.getEnfant(parentId));
    }

    // Parrainages enfant
    @GetMapping("/{parentId}/parrainages")
    public ResponseEntity<List<Paiement>> getParrainages(@PathVariable Long parentId) {
        return ResponseEntity.ok(parentService.getParrainagesEnfant(parentId));
    }

    // Confirmer utilisation des sommes
    @PostMapping("/{parentId}/parrainages/{paiementId}/confirmer")
    public ResponseEntity<String> confirmerUtilisation(
            @PathVariable Long parentId,
            @PathVariable Long paiementId
    ) {
        return ResponseEntity.ok(parentService.confirmerUtilisationSommes(parentId, paiementId));
    }

    // Télécharger rapport scolaire
    @GetMapping("/{parentId}/rapport-scolaire")
    public ResponseEntity<RapportScolaire> getRapportScolaire(@PathVariable Long parentId) {
        return ResponseEntity.ok(parentService.getRapportScolaire(parentId));
    }
}
