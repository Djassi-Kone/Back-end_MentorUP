package org.groupe11.lespetitsanges.Services;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.Entites.Enfant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${SPRING_MAIL_USERNAME}")
    private String from;

    @Value("${app.frontend.inscription-url}") // ex: https://frontend-app.com/inscription-parent
    private String baseUrl;

    /**
     * Envoie un email générique.
     */
    public void envoyerEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(from);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            mailSender.send(message);
            System.out.println("Email envoyé à " + to);
        } catch (Exception e) {
            System.err.println(" Erreur d’envoi email à " + to + " : " + e.getMessage());
        }
    }

    /**
     * Envoie l'email d'invitation au parent avec lien d’inscription unique.
     */
    public void envoyerLienInscriptionParent(Enfant enfant, String token, String associationNom, boolean dejaInscrit) {
        String lien = baseUrl + "?token=" + token;
        String subject = "Ajout de votre enfant à la plateforme";

        String body;
        if (dejaInscrit) {
            body = """
            Bonjour,

            L’association %s a ajouté un nouvel enfant (%s %s) à votre compte existant.

            Cliquez ici pour l’ajouter à votre tableau de bord :
            %s

            Ce lien est valide 3 jours et utilisable une seule fois.
            """.formatted(associationNom, enfant.getPrenom(), enfant.getNom(), lien);
        } else {
            body = """
            Bonjour,

            L’association %s a inscrit votre enfant (%s %s).

            Cliquez ici pour créer votre compte parent :
            %s

            Ce lien est valable 3 jours et utilisable une seule fois.
            """.formatted(associationNom, enfant.getPrenom(), enfant.getNom(), lien);
        }

        envoyerEmail(enfant.getEmailParent(), subject, body);
    }

}

