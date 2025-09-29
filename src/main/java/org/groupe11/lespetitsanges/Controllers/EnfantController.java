package org.groupe11.lespetitsanges.Controllers;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.DTO.EnfantDTO;
import org.groupe11.lespetitsanges.Entites.Enfant;
import org.groupe11.lespetitsanges.Repository.EnfantRepository;
import org.groupe11.lespetitsanges.Services.EnfantService;
import org.groupe11.lespetitsanges.Services.LienInscriptionParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enfants")
@RequiredArgsConstructor
public class EnfantController {

    @Autowired
    private EnfantService enfantService;
    @Autowired
    private EnfantRepository enfantRepository;
    @Autowired
    private LienInscriptionParentService lienInscriptionParentService;

    @PostMapping("create/{associationId}")
    public ResponseEntity<EnfantDTO> createEnfant(@RequestBody EnfantDTO dto,
                                                  @PathVariable Long associationId) {
        return ResponseEntity.ok(enfantService.createEnfant(dto, associationId));
    }

    @GetMapping
    public ResponseEntity<List<EnfantDTO>> getAllEnfants() {
        return ResponseEntity.ok(enfantService.getAllEnfants());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnfantDTO> getEnfantById(@PathVariable Long id) {
        return ResponseEntity.ok(enfantService.getEnfantById(id));
    }

    @PutMapping("/{id}/{associationId}")
    public ResponseEntity<EnfantDTO> updateEnfant(@PathVariable Long id,
                                                  @PathVariable Long associationId,
                                                  @RequestBody EnfantDTO dto) {
        return ResponseEntity.ok(enfantService.updateEnfant(id, dto, associationId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnfant(@PathVariable Long id) {
        enfantService.deleteEnfant(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activer/{associationId}")
    public ResponseEntity<Void> activerEnfant(@PathVariable Long id,
                                              @PathVariable Long associationId) {
        enfantService.activerEnfant(id, associationId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/desactiver/{associationId}")
    public ResponseEntity<Void> desactiverEnfant(@PathVariable Long id,
                                                 @PathVariable Long associationId) {
        enfantService.desactiverEnfant(id, associationId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/enfant/{id}/renvoyer-lien")
    public ResponseEntity<?> renvoyerLien(@PathVariable Long id) {
        Enfant enfant = enfantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable"));

        lienInscriptionParentService.renvoyerLienInscription(enfant);
        return ResponseEntity.ok("Lien renvoyé avec succès");
    }



}
