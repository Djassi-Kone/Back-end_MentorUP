package org.groupe11.lespetitsanges.Services;

import org.groupe11.lespetitsanges.Entites.*;
import org.groupe11.lespetitsanges.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParrainService {

    @Autowired
    private ParrainEnfantRepository parrainEnfantRepository;
    @Autowired
    private PaiementRepository paiementRepository;
    @Autowired
    private PayDepenseRepository payDepenseRepository;
    @Autowired
    private DepenseRepository depenseRepository;
    @Autowired
    private EnfantRepository enfantRepository;
    @Autowired
    private ParrainRepository parrainRepository;

    public ParrainService(ParrainEnfantRepository parrainEnfantRepository,
                          PaiementRepository paiementRepository,
                          PayDepenseRepository payDepenseRepository,
                          DepenseRepository depenseRepository,
                          EnfantRepository enfantRepository) {
        this.parrainEnfantRepository = parrainEnfantRepository;
        this.paiementRepository = paiementRepository;
        this.payDepenseRepository = payDepenseRepository;
        this.depenseRepository = depenseRepository;
        this.enfantRepository = enfantRepository;
    }

    // Parrainer un enfant
    public ParrainEnfant parrainerEnfant(Long parrainId, Long enfantId) {
        // Vérifier si le parrain existe
        Parrain parrain = parrainRepository.findById(parrainId)
                .orElseThrow(() -> new RuntimeException("Parrain introuvable"));

        // Vérifier si l'enfant existe
        Enfant enfant = enfantRepository.findById(enfantId)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable"));

        // Créer la relation Parrain-Enfant
        ParrainEnfant parrainEnfant = new ParrainEnfant();
        parrainEnfant.setParrain(parrain);
        parrainEnfant.setEnfant(enfant);
        parrainEnfant.setConfirmer(true);
        parrainEnfant.getDateParrainage(LocalDateTime.now());

        // Sauvegarder la relation
        return parrainEnfantRepository.save(parrainEnfant);
    }


    // Confirmer parrainage
    public ParrainEnfant confirmerParrainage(Long parrainEnfantId) {
        ParrainEnfant parrainage = parrainEnfantRepository.findById(parrainEnfantId)
                .orElseThrow(() -> new RuntimeException("Parrainage introuvable"));
        parrainage.setConfirmer(true);
        return parrainEnfantRepository.save(parrainage);
    }

    // Annuler parrainage
    public void annulerParrainage(Long parrainEnfantId) {
        ParrainEnfant parrainage = parrainEnfantRepository.findById(parrainEnfantId)
                .orElseThrow(() -> new RuntimeException("Parrainage introuvable"));
        parrainEnfantRepository.delete(parrainage);
    }

    // Faire un versement
    public Paiement faireVersement(Long parrainId, Long enfantId, Double montant) {
        // Récupérer l'enfant
        Enfant enfant = enfantRepository.findById(enfantId)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable"));

        // Récupérer le parrain
        Parrain parrain = parrainRepository.findById(parrainId)
                .orElseThrow(() -> new RuntimeException("Parrain introuvable"));

        // Créer le paiement
        Paiement paiement = new Paiement();
        paiement.setParrain(parrain);
        paiement.setEnfant(enfant);
        paiement.setMontant(montant);
        paiement.setDatePaiement(LocalDateTime.now());

        // Sauvegarder et retourner
        return paiementRepository.save(paiement);
    }


    // Consulter ses versements
    public List<Paiement> getVersementsByParrain(Long parrainId) {
        return paiementRepository.findByParrainId(parrainId);
    }

    // Consulter les dépenses faites avec ses versements
    public List<Depense> getDepensesByParrain(Long parrainId) {
        return depenseRepository.findDepensesByParrain(parrainId);
    }

    // Consulter les élèves parrainés
    public List<Enfant> getEnfantsParraines(Long parrainId) {
        return enfantRepository.findEnfantsByParrain(parrainId);
    }
}
