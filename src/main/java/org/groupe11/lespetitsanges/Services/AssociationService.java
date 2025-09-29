package org.groupe11.lespetitsanges.Services;

import org.groupe11.lespetitsanges.Entites.*;
import org.groupe11.lespetitsanges.Enums.StatutDemande;
import org.groupe11.lespetitsanges.Enums.TypeDemande;
import org.groupe11.lespetitsanges.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AssociationService {

    @Autowired
    private EnfantRepository enfantRepository;
    @Autowired
    private ParrainRepository parrainRepository;
    @Autowired
    private PaiementRepository paiementRepository;
    @Autowired
    private DepenseRepository depenseRepository;
    @Autowired
    private AssociationRepository associationRepository;
    @Autowired
    private BesoinRepository besoinRepository;
    @Autowired
    private  DemandeRepository demandeRepository;
    @Autowired
    private NotificationService notificationService;

    public AssociationService(EnfantRepository enfantRepository,
                              ParrainRepository parrainRepository,
                              PaiementRepository paiementRepository,
                              DepenseRepository depenseRepository,
                              AssociationRepository associationRepository) {
        this.enfantRepository = enfantRepository;
        this.parrainRepository = parrainRepository;
        this.paiementRepository = paiementRepository;
        this.depenseRepository = depenseRepository;
        this.associationRepository = associationRepository;
    }

    // Lister enfants
    public List<Enfant> getAllEnfants() {
        return enfantRepository.findAll();
    }

    public List<Enfant> getEnfantsParraines() {
        return enfantRepository.findEnfantsParraines();
    }

    public List<Enfant> getEnfantsNonParraines() {
        return enfantRepository.findEnfantsNonParraines();
    }


    // Enfants actifs / inactifs
    public List<Enfant> getEnfantsActifs() {
        return enfantRepository.findByActifTrue();
    }

    public List<Enfant> getEnfantsInactifs() {
        return enfantRepository.findByActifFalse();
    }

    // Recherche par association
    public List<Enfant> getEnfantsByAssociation(Long associationId) {
        return enfantRepository.findByAssociationId(associationId);
    }

    // Recherche par parent
    public List<Enfant> getEnfantsByParent(Long parentId) {
        return enfantRepository.findByParentId(parentId);
    }

    // Recherche par niveau d’étude
    public List<Enfant> getEnfantsByNiveauEtude(String niveauEtude) {
        return enfantRepository.findByNiveauEtude(niveauEtude);
    }

    // Recherche par sexe
    public List<Enfant> getEnfantsBySexe(String sexe) {
        return enfantRepository.findBySexe(sexe);
    }

    // Paiement
    public Paiement enregistrerPaiement(Paiement paiement) {
        paiement.setDatePaiement(LocalDateTime.now());
        return paiementRepository.save(paiement);
    }

    public List<Paiement> listerPaiements() {
        return paiementRepository.findAll();
    }

    // Dépenses
    public Depense enregistrerDepense(Depense depense) {
        depense.setDateDepense(LocalDate.now());
        return depenseRepository.save(depense);
    }

    public List<Depense> listerDepenses() {
        return depenseRepository.findAll();
    }

    // Demande transfert de fonds
    public String demanderTransfertFonds(Double montant) {
        return "Demande de transfert de " + montant + " FCFA envoyée.";

    }

    // Demande de parrainage
    public Demande creerDemandeParrainage(Long enfantId, Long parrainId, String extraMessage) {
        Enfant enfant = enfantRepository.findById(enfantId)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable"));

        Parrain parrain = parrainRepository.findById(parrainId)
                .orElseThrow(() -> new RuntimeException("Parrain introuvable"));

        Demande demande = new Demande();
        demande.setType(TypeDemande.PARRAINAGE);
        demande.setStatut(StatutDemande.EN_ATTENTE);
        demande.setDateDemande(LocalDateTime.now());
        demande.setParrain(parrain);
        demande.setEnfants(List.of(enfant));
        demande.setDescription("Demande de parrainage pour l’enfant " + enfant.getNom());

        Demande saved = demandeRepository.save(demande);

        return saved;
    }


    // Signaler besoin enfant
    public String signalerBesoin(Long enfantId, String besoin) {
        return "Besoin signalé pour l’enfant " + enfantId + " : " + besoin;
    }

    // Consulter infos
    public Enfant getEnfant(Long enfantId) {
        return enfantRepository.findById(enfantId).orElseThrow();
    }

    public Parrain getParrain(Long parrainId) {
        return parrainRepository.findById(parrainId).orElseThrow();
    }

    // Profil Association
    public Association getProfil(Long id) {
        return associationRepository.findById(id).orElseThrow();
    }

    public Association modifierProfil(Long id, Association modif, MultipartFile photo) throws IOException {
        Association a = associationRepository.findById(id).orElseThrow();
        a.setNom(modif.getNom());
        a.setEmail(modif.getEmail());
        a.setNumeroTel(modif.getNumeroTel());
        a.setAdresse(modif.getAdresse());
        if (photo != null && !photo.isEmpty()) {
            a.setPhotoProfil(modif.getPhotoProfil());
        }
        return associationRepository.save(a);
    }

    // Répartir paiement sur les besoins
    public Map<Long, Double> repartirPaiement(Long paiementId) {
        Paiement paiement = paiementRepository.findById(paiementId)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable"));

        Enfant enfant = paiement.getEnfant();
        Double montantRestant = paiement.getMontant();

        Map<Long, Double> repartition = new HashMap<>();

        for (Besoin besoin : enfant.getBesoins()) {
            if (!besoin.isSatisfait() && montantRestant > 0) {
                Double montantBesoin = besoin.getMontantEstimer();

                if (montantRestant >= montantBesoin) {
                    // Le besoin est totalement couvert
                    besoin.setSatisfait(true);
                    besoin.setMontantEstimer(0.0);
                    montantRestant -= montantBesoin;
                    repartition.put(besoin.getId(), montantBesoin);
                } else {
                    // Besoin partiellement couvert
                    besoin.setMontantEstimer(montantBesoin - montantRestant);
                    repartition.put(besoin.getId(), montantRestant);
                    montantRestant = 0.0;
                }
                besoinRepository.save(besoin);
            }
        }

        // Sauvegarde de la répartition dans le paiement
        paiement.setRepartition(
                repartition.entrySet().stream()
                        .map(e -> "Besoin " + e.getKey() + " → " + e.getValue() + " FCFA")
                        .toList()
        );

        paiementRepository.save(paiement);

        return repartition;
    }



}
