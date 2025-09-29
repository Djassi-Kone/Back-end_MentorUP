package org.groupe11.lespetitsanges.Services;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.Entites.Demande;
import org.groupe11.lespetitsanges.Enums.StatutDemande;
import org.groupe11.lespetitsanges.Enums.TypeDemande;
import org.groupe11.lespetitsanges.Repository.DemandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DemandeService {

    @Autowired
    private DemandeRepository demandeRepository;

    // CREATE
   /* public Demande creerDemande(Demande demande) {
        demande.setDateCreation(LocalDateTime.now());
        demande.setStatut(StatutDemande.EN_ATTENTE);
        return demandeRepository.save(demande);
    }*/

    // READ - par id
    public Demande getDemande(Long id) {
        return demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));
    }

    // READ - toutes
    public List<Demande> getAllDemandes() {
        return demandeRepository.findAll();
    }

    // READ - par statut
    public List<Demande> getDemandesParStatut(StatutDemande statut) {
        return demandeRepository.findByStatut(statut);
    }

    // READ - par type
    public List<Demande> getDemandesParType(TypeDemande type) {
        return demandeRepository.findByType(type);
    }

    // UPDATE - valider
    public Demande validerDemande(Long id) {
        Demande demande = getDemande(id);
        demande.setStatut(StatutDemande.ACCEPTER);
        demande.setDateValidation(LocalDateTime.now());
        return demandeRepository.save(demande);
    }

    // UPDATE - rejeter
    public Demande rejeterDemande(Long id) {
        Demande demande = getDemande(id);
        demande.setStatut(StatutDemande.REFUSER);
        demande.setDateValidation(LocalDateTime.now());
        return demandeRepository.save(demande);
    }

    // DELETE
    public void supprimerDemande(Long id) {
        demandeRepository.deleteById(id);
    }
}

