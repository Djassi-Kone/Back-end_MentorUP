package org.groupe11.lespetitsanges.Services;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.groupe11.lespetitsanges.Entites.Notification;
import org.groupe11.lespetitsanges.Entites.Utilisateur;
import org.groupe11.lespetitsanges.Enums.StatutNotif;
import org.groupe11.lespetitsanges.Enums.TypeNotification;
import org.groupe11.lespetitsanges.Repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class NotificationService {

    @Autowired
    private JavaMailSender mailSender;
    @Autowired
    NotificationRepository notificationRepository;

    public void envoyerNotification(Utilisateur destinataire, TypeNotification type, String message, Map<String,Object> payload) {

        String subject = getSubjectByType(type);
        String body = buildEmailBody(destinataire, type, message, payload);

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

            helper.setTo(destinataire.getEmail());
            helper.setSubject(subject);
            helper.setText(body, true);

            mailSender.send(mimeMessage);

            // sauvegarde notification en base
            Notification notif = new Notification();
            notif.setTitre(subject);
            notif.setMessage(body);
            notif.setDateEnvoi(LocalDateTime.now());
            notif.setType(type);
            notif.setStatut(StatutNotif.ENVOYER);

            notificationRepository.save(notif);

        } catch (MessagingException e) {
            // si erreur, on sauvegarde avec statut EN_ATTENTE
            Notification notif = new Notification();
            notif.setTitre(subject);
            notif.setMessage(body);
            notif.setDateEnvoi(LocalDateTime.now());
            notif.setType(type);
            notif.setStatut(StatutNotif.EN_ATTENTE);
            notificationRepository.save(notif);

            throw new RuntimeException("Erreur lors de l'envoi de l'email: " + e.getMessage());
        }
    }

    private String getSubjectByType(TypeNotification type) {
        return switch (type) {
            case DEMANDE_PARRAINAGE -> "Vous avez une nouvelle demande de parrainage." ;
            case DEMANDE_TRANSFERT_FOND -> "Demande de transfert de fonds.";
            case PAIEMENT -> "Confirmation de paiement.";
            case INSCRIPTION -> "Bienvenue dans MentorUP.";
            case NOUVEAU_RAPPORT_GENERER -> "Nouveau rapport disponible.";
            case NOUVELLE_DEPENSE_FAITE -> "Nouvelle dépense enregistrée.";
            case NOUVEAU_BESOIN -> "Un nouveau besoin a été signalé.";
            case BESOIN_REGLER -> "Un besoin a été réglé avec succès.";
            case CONFIRMATION_PARENT -> "Confirmation d’un parent.";
            case CONFIRMATION_PAYMENT -> "Confirmation du paiement.";
            case DEACTIVATION -> "Compte désactivé.";
            case ACTIVATION -> "Compte activé.";
        };
    }

    private String buildEmailBody(Utilisateur user, TypeNotification type, String extraMessage, Map<String,Object> payload) {
        return switch (type) {
            case DEMANDE_PARRAINAGE -> "Bonjour " + user.getNom() + ",<br>" +
                    "Nous sollicitons votre parrainage pour l’enfant <b>" +
                    (payload.get("enfantNom") != null ? payload.get("enfantNom").toString() : "Nom non disponible") + "</b>.<br>" + extraMessage;
            case DEMANDE_TRANSFERT_FOND -> "Bonjour " + user.getNom() + ",<br>" +
                    "Une demande de transfert de fonds est en attente.<br>" + extraMessage;
            case PAIEMENT -> "Bonjour " + user.getNom() + ",<br>" +
                    "Votre paiement de <b>" + payload.get("montant") + " FCFA</b> pour l'enfant " +
                    payload.get("enfantNom") + " a été enregistré avec succès.<br>" + extraMessage;
            case INSCRIPTION -> "Bonjour " + user.getNom() + ",<br>" +
                    "Bienvenue à vous sur l'application MentorUP.<br>" + extraMessage;
            case NOUVEAU_RAPPORT_GENERER -> "Bonjour " + user.getNom() + ",<br>" +
                    "Un nouveau rapport scolaire pour votre enfant parrainé est disponible.<br>" + extraMessage;
            case NOUVELLE_DEPENSE_FAITE -> "Bonjour " + user.getNom() + ",<br>" +
                    "Une nouvelle dépense a été effectuée pour l'enfant <b>" + payload.get("enfantNom") + "</b>.<br>" + extraMessage;
            case NOUVEAU_BESOIN -> "Bonjour " + user.getNom() + ",<br>" +
                    "Un nouveau besoin a été signalé pour l'enfant <b>" + payload.get("enfantNom") + "</b>.<br>" + extraMessage;
            case BESOIN_REGLER -> "Bonjour " + user.getNom() + ",<br>" +
                    "Un besoin a été réglé avec vos contributions.<br>" + extraMessage;
            case CONFIRMATION_PARENT -> "Bonjour " + user.getNom() + ",<br>" +
                    "Un parent a confirmé l'utilisation des fonds pour son enfant.<br>" + extraMessage;
            case CONFIRMATION_PAYMENT -> "Bonjour " + user.getNom() + ",<br>" +
                    "Votre paiement a été confirmé par l'association.<br>" + extraMessage;
            case DEACTIVATION -> "Bonjour " + user.getNom() + ",<br>" +
                    "Votre compte a été désactivé.<br>" + extraMessage;
            case ACTIVATION -> "Bonjour " + user.getNom() + ",<br>" +
                    "Votre compte a été activé, vous pouvez utiliser l'application en toute sécurité.<br>" + extraMessage;
        };
    }

    public void marquerCommeVu(Long notifId) {
        Notification notif = notificationRepository.findById(notifId)
                .orElseThrow(() -> new RuntimeException("Notification introuvable"));
        notif.setStatut(StatutNotif.VU);
        notificationRepository.save(notif);
    }


    public List<Notification> filtrerNotifications(
            TypeNotification type,
            StatutNotif statut,
            Utilisateur expediteur,
            Utilisateur destinataire
    ) {
        // Si aucun filtre, on renvoie tout
        if (type == null && statut == null && expediteur == null && destinataire == null) {
            return notificationRepository.findAll();
        }

        // les différents types de filtres
        if (type != null && statut != null) {
            return notificationRepository.findByTypeAndStatut(type, statut);
        }
        if (expediteur != null && destinataire != null) {
            return notificationRepository.findByExpediteurAndDestinataire(expediteur, destinataire);
        }
        if (type != null) {
            return notificationRepository.findByType(type);
        }
        if (statut != null) {
            return notificationRepository.findByStatut(statut);
        }
        if (expediteur != null) {
            return notificationRepository.findByExpediteur(expediteur);
        }
        if (destinataire != null) {
            return notificationRepository.findByDestinataire(destinataire);
        }

        return List.of();
    }

    public Notification getNotificationById(Long notifId) {
        return notificationRepository.findById(notifId)
                .orElseThrow(() -> new RuntimeException("Notification introuvable"));
    }


}
