package org.groupe11.lespetitsanges.Services;

import org.groupe11.lespetitsanges.Entites.*;
import org.groupe11.lespetitsanges.Repository.EnfantRepository;
import org.groupe11.lespetitsanges.Repository.PaiementRepository;
import org.groupe11.lespetitsanges.Repository.ParentRepository;
import org.groupe11.lespetitsanges.Repository.RapportScolaireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ParentService {

    @Autowired
    private ParentRepository parentRepository;
    @Autowired
    private EnfantRepository enfantRepository;
    @Autowired
    private PaiementRepository paiementRepository;
    @Autowired
    private RapportScolaireRepository rapportScolaireRepository;

    public ParentService(ParentRepository parentRepository,
                         EnfantRepository enfantRepository,
                         PaiementRepository paiementRepository,
                         RapportScolaireRepository rapportScolaireRepository) {
        this.parentRepository = parentRepository;
        this.enfantRepository = enfantRepository;
        this.paiementRepository = paiementRepository;
        this.rapportScolaireRepository = rapportScolaireRepository;
    }

    //


    // Profil Parent
    public Parent getProfil(Long parentId) {
        return parentRepository.findById(parentId).orElseThrow();
    }

    public Parent modifierProfil(Long parentId, Parent modif, MultipartFile photo) throws IOException {
        Parent parent = parentRepository.findById(parentId).orElseThrow();
        parent.setNom(modif.getNom());
        parent.setPrenom(modif.getPrenom());
        parent.setEmail(modif.getEmail());
        parent.setNumeroTel(modif.getNumeroTel());
        if (photo != null && !photo.isEmpty()) {
            parent.setPhotoProfil(modif.getPhotoProfil());
        }
        return parentRepository.save(parent);
    }

    // Consulter infos de l'enfant
    public Enfant getEnfant(Long parentId) {
        Parent parent = parentRepository.findById(parentId).orElseThrow();
        return enfantRepository.findByParentId(parent.getId()).stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Enfant introuvable pour ce parent"));
    }

    // Consulter informations sur le parrainage de l'enfant
    public List<Paiement> getParrainagesEnfant(Long parentId) {
        Enfant enfant = getEnfant(parentId);
        return paiementRepository.findByEnfantId(enfant.getId());
    }

    // Confirmer au parrain que les sommes ont été utilisées
    public String confirmerUtilisationSommes(Long parentId, Long paiementId) {
        Paiement paiement = paiementRepository.findById(paiementId).orElseThrow();
        Enfant enfant = getEnfant(parentId);
        if (!paiement.getEnfant().getId().equals(enfant.getId())) {
            throw new RuntimeException("Paiement non associé à votre enfant");
        }
        paiement.setConfirmationParent(true);
        paiementRepository.save(paiement);
        return "Confirmation envoyée au parrain pour le paiement " + paiementId;
    }

    // Télécharger rapport scolaire
    public RapportScolaire getRapportScolaire(Long parentId) {
        Enfant enfant = getEnfant(parentId);
        return rapportScolaireRepository.findByEnfantId(enfant.getId()).stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Rapport scolaire non trouvé"));
    }
}
