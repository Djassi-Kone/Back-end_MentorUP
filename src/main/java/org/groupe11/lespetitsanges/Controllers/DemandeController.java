package org.groupe11.lespetitsanges.Controllers;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.Entites.Demande;
import org.groupe11.lespetitsanges.Enums.StatutDemande;
import org.groupe11.lespetitsanges.Enums.TypeDemande;
import org.groupe11.lespetitsanges.Services.DemandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/demandes")
@RequiredArgsConstructor
public class DemandeController {

    @Autowired
    private DemandeService demandeService;

   /* @PostMapping
    public ResponseEntity<Demande> creerDemande(@RequestBody Demande demande) {
        return ResponseEntity.ok(demandeService.creerDemande(demande));
    }*/

    @GetMapping("/{id}")
    public ResponseEntity<Demande> getDemande(@PathVariable Long id) {
        return ResponseEntity.ok(demandeService.getDemande(id));
    }

    @GetMapping
    public ResponseEntity<List<Demande>> getAllDemandes() {
        return ResponseEntity.ok(demandeService.getAllDemandes());
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Demande>> getDemandesParStatut(@PathVariable StatutDemande statut) {
        return ResponseEntity.ok(demandeService.getDemandesParStatut(statut));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Demande>> getDemandesParType(@PathVariable TypeDemande type) {
        return ResponseEntity.ok(demandeService.getDemandesParType(type));
    }

    @PutMapping("/{id}/valider")
    public ResponseEntity<Demande> validerDemande(@PathVariable Long id) {
        return ResponseEntity.ok(demandeService.validerDemande(id));
    }

    @PutMapping("/{id}/rejeter")
    public ResponseEntity<Demande> rejeterDemande(@PathVariable Long id) {
        return ResponseEntity.ok(demandeService.rejeterDemande(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerDemande(@PathVariable Long id) {
        demandeService.supprimerDemande(id);
        return ResponseEntity.noContent().build();
    }
}

