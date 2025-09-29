package org.groupe11.lespetitsanges.Services;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.DTO.EnfantDTO;
import org.groupe11.lespetitsanges.Entites.Association;
import org.groupe11.lespetitsanges.Entites.Enfant;
import org.groupe11.lespetitsanges.Enums.TypeNotification;
import org.groupe11.lespetitsanges.Repository.AssociationRepository;
import org.groupe11.lespetitsanges.Repository.EnfantRepository;
import org.groupe11.lespetitsanges.Repository.ParentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnfantService {

    @Autowired
    private EnfantRepository enfantRepository;
    @Autowired
    private AssociationRepository associationRepository;
    @Autowired
    private ParentRepository parentRepository;
    @Autowired
    private NotificationService notificationService;
    @Autowired
    private  LienInscriptionParentService lienInscriptionParentService;

    // --- CREATE ---
    public EnfantDTO createEnfant(EnfantDTO dto, Long associationId) {
        Enfant enfant = toEntity(dto);

        Association association = associationRepository.findById(associationId)
                .orElseThrow(() -> new RuntimeException("Association introuvable"));
        enfant.setAssociation(association);

        Enfant saved = enfantRepository.save(enfant);

        // Génère et envoie le lien d’inscription au parent
        lienInscriptionParentService.envoyerLienInscription(saved);

        return toDTO(saved);
    }


    // --- GET ALL ---
    public List<EnfantDTO> getAllEnfants() {
        return enfantRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // --- GET BY ID ---
    public EnfantDTO getEnfantById(Long id) {
        Enfant enfant = enfantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable"));
        return toDTO(enfant);
    }

    // --- UPDATE ---
    public EnfantDTO updateEnfant(Long id, EnfantDTO dto, Long associationId) {
        Enfant enfant = enfantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable"));

        Association association = associationRepository.findById(associationId)
                .orElseThrow(() -> new RuntimeException("Association introuvable"));

        enfant.setNom(dto.getNom());
        enfant.setPrenom(dto.getPrenom());
        enfant.setSexe(dto.getSexe());
        enfant.setDateNaissance(dto.getDateNaissance());
        enfant.setNiveauEtude(dto.getNiveauEtude());
        enfant.setPhotoProfil(dto.getPhotoProfil());
        enfant.setEtat_sante(dto.getEtat_sante());
        enfant.setAdresse(dto.getAdresse());
        //enfant.setParent(dto.getParentId() != null ? parentRepository.findById(dto.getParentId().getId()).orElse(null) : null);
        enfant.setAssociation(association);

        Enfant saved = enfantRepository.save(enfant);

        return toDTO(saved);
    }

    // --- DELETE ---
    public void deleteEnfant(Long id) {
        Enfant enfant = enfantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable"));
        enfantRepository.delete(enfant);
    }

    // --- ACTIVER ---
    public void activerEnfant(Long id, Long associationId) {
        Enfant enfant = enfantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable"));
        enfant.setActif(true);
        enfantRepository.save(enfant);

        Association association = associationRepository.findById(associationId)
                .orElseThrow(() -> new RuntimeException("Association introuvable"));

        if (enfant.getParent() != null) {
            notificationService.envoyerNotification(
                    enfant.getParent(),
                    TypeNotification.ACTIVATION,
                    "L'association " + association.getNom() + " a activé le profil de votre enfant.",
                    null
            );
        }
    }

    // --- DESACTIVER ---
    public void desactiverEnfant(Long id, Long associationId) {
        Enfant enfant = enfantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable"));
        enfant.setActif(false);
        enfantRepository.save(enfant);

        Association association = associationRepository.findById(associationId)
                .orElseThrow(() -> new RuntimeException("Association introuvable"));

        if (enfant.getParent() != null) {
            notificationService.envoyerNotification(
                    enfant.getParent(),
                    TypeNotification.DEACTIVATION,
                    "L'association " + association.getNom() + " a désactivé le profil de votre enfant.",
                    null
            );
        }
    }

    // --- MAPPERS ---
    private EnfantDTO toDTO(Enfant enfant) {
        EnfantDTO dto = new EnfantDTO();
        dto.setId(enfant.getId());
        dto.setNom(enfant.getNom());
        dto.setPrenom(enfant.getPrenom());
        dto.setSexe(enfant.getSexe());
        dto.setDateNaissance(enfant.getDateNaissance());
        dto.setNiveauEtude(enfant.getNiveauEtude());
        dto.setPhotoProfil(enfant.getPhotoProfil());
        dto.setEtat_sante(enfant.getEtat_sante());
        dto.setAdresse(enfant.getAdresse());
        dto.setActif(enfant.isActif());
        //dto.setParent(enfant.getParentId());
        //dto.setAssociation(enfant.getAssociation());
        return dto;
    }

    private Enfant toEntity(EnfantDTO dto) {
        Enfant enfant = new Enfant();
        enfant.setNom(dto.getNom());
        enfant.setPrenom(dto.getPrenom());
        enfant.setSexe(dto.getSexe());
        enfant.setDateNaissance(dto.getDateNaissance());
        enfant.setNiveauEtude(dto.getNiveauEtude());
        enfant.setPhotoProfil(dto.getPhotoProfil());
        enfant.setEtat_sante(dto.getEtat_sante());
        enfant.setAdresse(dto.getAdresse());
        enfant.setActif(dto.isActif());
        //enfant.setParent(dto.getParent());
        //enfant.setAssociation(dto.getAssociation());
        return enfant;
    }
}

