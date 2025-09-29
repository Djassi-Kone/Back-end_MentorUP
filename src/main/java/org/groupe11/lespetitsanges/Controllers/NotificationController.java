package org.groupe11.lespetitsanges.Controllers;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.Entites.Notification;
import org.groupe11.lespetitsanges.Entites.Utilisateur;
import org.groupe11.lespetitsanges.Enums.StatutNotif;
import org.groupe11.lespetitsanges.Enums.TypeNotification;
import org.groupe11.lespetitsanges.Repository.UtilisateurRepository;
import org.groupe11.lespetitsanges.Services.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    @Autowired
    private NotificationService notificationService;
    @Autowired
    private UtilisateurRepository utilisateurRepository;

    //Envoyer une notification
    @PostMapping("/envoyer/{destinataireId}")
    public String envoyerNotification(
            @PathVariable Long destinataireId,
            @RequestParam TypeNotification type,
            @RequestParam(required = false) String extraMessage,
            @RequestParam Map<String,Object> payload
    ) {
        Utilisateur destinataire = utilisateurRepository.findById(destinataireId)
                .orElseThrow(() -> new RuntimeException("Destinataire introuvable"));

        notificationService.envoyerNotification(destinataire, type, extraMessage, payload);
        return "Notification envoyée à " + destinataire.getNom();
    }

    //Marquer comme vue
    @PutMapping("/{notifId}/vu")
    public String marquerCommeVu(@PathVariable Long notifId) {
        notificationService.marquerCommeVu(notifId);
        return "Notification " + notifId + " marquée comme vue.";
    }

    // Filtrer les notifications
    @GetMapping("/filtrer")
    public List<Notification> filtrerNotifications(
            @RequestParam(required = false) TypeNotification type,
            @RequestParam(required = false) StatutNotif statut,
            @RequestParam(required = false) Long expediteurId,
            @RequestParam(required = false) Long destinataireId
    ) {
        Utilisateur expediteur = null;
        Utilisateur destinataire = null;

        if (expediteurId != null) {
            expediteur = utilisateurRepository.findById(expediteurId)
                    .orElseThrow(() -> new RuntimeException("Expéditeur introuvable"));
        }
        if (destinataireId != null) {
            destinataire = utilisateurRepository.findById(destinataireId)
                    .orElseThrow(() -> new RuntimeException("Destinataire introuvable"));
        }

        return notificationService.filtrerNotifications(type, statut, expediteur, destinataire);
    }

    // Lister toutes les notifications
    @GetMapping
    public List<Notification> getAllNotifications() {
        return notificationService.filtrerNotifications(null, null, null, null);
    }

    // Récupérer une notification par ID
    @GetMapping("/{notifId}")
    public Notification getNotification(@PathVariable Long notifId) {
        return notificationService.getNotificationById(notifId);
    }
}
