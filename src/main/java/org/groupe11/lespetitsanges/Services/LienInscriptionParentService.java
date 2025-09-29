package org.groupe11.lespetitsanges.Services;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.Entites.Enfant;
import org.groupe11.lespetitsanges.Entites.LienInscriptionParent;
import org.groupe11.lespetitsanges.Entites.Parent;
import org.groupe11.lespetitsanges.Entites.Utilisateur;
import org.groupe11.lespetitsanges.Repository.EnfantRepository;
import org.groupe11.lespetitsanges.Repository.LienInscriptionParentRepository;
import org.groupe11.lespetitsanges.Repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LienInscriptionParentService {

    @Autowired
    private LienInscriptionParentRepository lienRepo;
    @Autowired
    private EmailService emailService;
    @Autowired
    private UtilisateurRepository utilisateursRepository;
    @Autowired
    private EnfantRepository enfantRepository;

    public String genererLienInscription(Enfant enfant) {
        String generatelien = UUID.randomUUID().toString();
        LienInscriptionParent lien = new LienInscriptionParent();
        lien.setLienInscription(generatelien);
        lien.setEnfant(enfant);
        lien.setExpiration(LocalDateTime.now().plusDays(3)); // expire après 3 jours

        lienRepo.save(lien);

        return "https://ton-appli.com/inscription-parent?token=" + generatelien;
    }

    public void envoyerLienInscription(Enfant enfant) {
        String lien = genererLienInscription(enfant);
        emailService.envoyerEmail(
                enfant.getEmailParent(),
                "Lien d'inscription à l'application",
                "Bonjour,\n\nVotre enfant a été inscrit par l'association.\n" +
                        "Veuillez vous inscrire ici : " + lien + "\n\nCe lien est valable 3 jours."
        );
    }

    public String traiterLienEtRediriger(String liengenerer) {
        Optional<LienInscriptionParent> lienOpt = lienRepo.findByLienInscription(liengenerer)
                .filter(LienInscriptionParent::estValide);

        if (lienOpt.isEmpty()) {
            return "https://frontend-app.com/lien-expire";
        }

        LienInscriptionParent lien = lienOpt.get();
        Enfant enfant = lien.getEnfant();

        // Marquer le lien comme utilisé
        lien.setUtiliser(true);
        lienRepo.save(lien);

        // Vérifie si le parent existe déjà
        Optional<Utilisateur> utilisateurOpt = utilisateursRepository.findByEmail(enfant.getEmailParent());
        if (utilisateurOpt.isPresent() && utilisateurOpt.get() instanceof Parent parent) {
            // Le parent existe déjà, on le relie au nouvel enfant
            enfant.setParent(parent);
            enfantRepository.save(enfant);

            return "https://frontend-app.com/dashboard-parent?success=child-linked";
        }

        // Sinon, le parent n'est pas encore inscrit → redirige vers inscription
        return "https://frontend-app.com/inscription-parent?enfantId=" + enfant.getId();
    }


    public void renvoyerLienInscription(Enfant enfant) {
        lienRepo.findByEnfantAndUtiliserFalse(enfant)
                .ifPresentOrElse(
                        lien -> {
                            String lienComplet = "https://frontend-app.com/inscription-parent?token=" + lien.getLienInscription();
                            emailService.envoyerEmail(
                                    enfant.getEmailParent(),
                                    "Renvoi du lien d'inscription",
                                    "Voici un nouveau lien pour vous inscrire : " + lienComplet
                            );
                        },
                        () -> envoyerLienInscription(enfant) // régénère si aucun lien valide
                );
    }

    public boolean parentExisteDeja(Enfant enfant) {
        String email = enfant.getEmailParent();
        return utilisateursRepository.findByEmail(email)
                .filter(user -> user instanceof Parent)
                .isPresent();
    }


}

