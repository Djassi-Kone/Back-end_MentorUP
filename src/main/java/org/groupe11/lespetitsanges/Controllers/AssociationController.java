package org.groupe11.lespetitsanges.Controllers;

import org.groupe11.lespetitsanges.Entites.*;
import org.groupe11.lespetitsanges.Repository.EnfantRepository;
import org.groupe11.lespetitsanges.Services.AssociationService;
import org.groupe11.lespetitsanges.Services.LienInscriptionParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/association")
public class AssociationController {

    @Autowired
    private AssociationService associationService;
    @Autowired
    private EnfantRepository enfantRepository;
    @Autowired
    private LienInscriptionParentService lienInscriptionParentService;

    public AssociationController(AssociationService associationService) {
        this.associationService = associationService;
    }

    @PostMapping("/renvoyer-lien/{enfantId}")
    public ResponseEntity<?> renvoyerLien(@PathVariable Long enfantId) {
        Enfant enfant = enfantRepository.findById(enfantId)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable"));

        lienInscriptionParentService.renvoyerLienInscription(enfant);
        return ResponseEntity.ok("Lien renvoyé avec succès !");
    }


    // Lister enfants
    @GetMapping("/list-enfants")
    public ResponseEntity<List<Enfant>> getAllEnfants() {
        return ResponseEntity.ok(associationService.getAllEnfants());
    }

    @GetMapping("/list-enfants/parrainer")
    public ResponseEntity<List<Enfant>> getEnfantsParraines() {
        return ResponseEntity.ok(associationService.getEnfantsParraines());
    }

    @GetMapping("/list-enfants/non-parraines")
    public ResponseEntity<List<Enfant>> getEnfantsNonParraines() {
        return ResponseEntity.ok(associationService.getEnfantsNonParraines());
    }

    // Actifs / Inactifs
    @GetMapping("/enfants/actifs")
    public ResponseEntity<List<Enfant>> getEnfantsActifs() {
        return ResponseEntity.ok(associationService.getEnfantsActifs());
    }

    @GetMapping("/enfants/inactifs")
    public ResponseEntity<List<Enfant>> getEnfantsInactifs() {
        return ResponseEntity.ok(associationService.getEnfantsInactifs());
    }

    // Par association
    @GetMapping("/enfants/association/{id}")
    public ResponseEntity<List<Enfant>> getEnfantsByAssociation(@PathVariable Long id) {
        return ResponseEntity.ok(associationService.getEnfantsByAssociation(id));
    }

    // Par parent
    @GetMapping("/enfants/parent/{id}")
    public ResponseEntity<List<Enfant>> getEnfantsByParent(@PathVariable Long id) {
        return ResponseEntity.ok(associationService.getEnfantsByParent(id));
    }

    // Par niveau d’étude
    @GetMapping("/enfants/niveau/{niveau}")
    public ResponseEntity<List<Enfant>> getEnfantsByNiveauEtude(@PathVariable String niveau) {
        return ResponseEntity.ok(associationService.getEnfantsByNiveauEtude(niveau));
    }

    // Par sexe
    @GetMapping("/enfants/sexe/{sexe}")
    public ResponseEntity<List<Enfant>> getEnfantsBySexe(@PathVariable String sexe) {
        return ResponseEntity.ok(associationService.getEnfantsBySexe(sexe));
    }

    //  Paiements
    @PostMapping("/save-paiements")
    public ResponseEntity<Paiement> enregistrerPaiement(@RequestBody Paiement paiement) {
        return ResponseEntity.ok(associationService.enregistrerPaiement(paiement));
    }

    @GetMapping("/list-paiements")
    public ResponseEntity<List<Paiement>> listerPaiements() {
        return ResponseEntity.ok(associationService.listerPaiements());
    }

    // Dépenses
    @PostMapping("/save-depenses")
    public ResponseEntity<Depense> enregistrerDepense(@RequestBody Depense depense) {
        return ResponseEntity.ok(associationService.enregistrerDepense(depense));
    }

    @GetMapping("/list-depenses")
    public ResponseEntity<List<Depense>> listerDepenses() {
        return ResponseEntity.ok(associationService.listerDepenses());
    }

    // Demandes
    @PostMapping("/demade-transfert-fond")
    public ResponseEntity<String> demanderTransfert(@RequestParam Double montant) {
        return ResponseEntity.ok(associationService.demanderTransfertFonds(montant));
    }

    @PostMapping("/demande-parrainage/{enfantId}")
    public ResponseEntity<Demande> demanderParrainage(@PathVariable Long enfantId,
                                                      @PathVariable Long parrainId,
                                                      @RequestParam String extraMessage) {
        return ResponseEntity.ok(associationService.creerDemandeParrainage (enfantId, parrainId, extraMessage));
    }

    @PostMapping("/enfants/{enfantId}/besoin")
    public ResponseEntity<String> signalerBesoin(@PathVariable Long enfantId, @RequestParam String besoin) {
        return ResponseEntity.ok(associationService.signalerBesoin(enfantId, besoin));
    }

    // Consulter infos
    @GetMapping("/detail-enfants/{id}")
    public ResponseEntity<Enfant> getEnfant(@PathVariable Long id) {
        return ResponseEntity.ok(associationService.getEnfant(id));
    }

    @GetMapping("/detail-parrains/{id}")
    public ResponseEntity<Parrain> getParrain(@PathVariable Long id) {
        return ResponseEntity.ok(associationService.getParrain(id));
    }

    // Profil Association
    @GetMapping("/{id}/profil")
    public ResponseEntity<Association> getProfil(@PathVariable Long id) {
        return ResponseEntity.ok(associationService.getProfil(id));
    }

    @PutMapping("/{id}/modif-profil")
    public ResponseEntity<Association> modifierProfil(
            @PathVariable Long id,
            @RequestPart("data") Association modif,
            @RequestPart(value = "photo", required = false) MultipartFile photo) throws IOException {
        return ResponseEntity.ok(associationService.modifierProfil(id, modif, photo));
    }

    @PostMapping("/paiements/{paiementId}/repartir")
    public ResponseEntity<Map<Long, Double>> repartirPaiement(@PathVariable Long paiementId) {
        return ResponseEntity.ok(associationService.repartirPaiement(paiementId));
    }


}
