package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Notification;
import org.groupe11.lespetitsanges.Entites.Utilisateur;
import org.groupe11.lespetitsanges.Enums.StatutNotif;
import org.groupe11.lespetitsanges.Enums.TypeNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository  extends JpaRepository<Notification, Long> {

    List<Notification> findByType(TypeNotification type);

    List<Notification> findByStatut(StatutNotif statut);

    List<Notification> findByExpediteur(Utilisateur expediteur);

    List<Notification> findByDestinataire(Utilisateur destinataire);

    // combinaison de plusieurs critères
    List<Notification> findByTypeAndStatut(TypeNotification type, StatutNotif statut);

    List<Notification> findByExpediteurAndDestinataire(Utilisateur expediteur, Utilisateur destinataire);

    List<Notification> findByTypeAndDestinataire(TypeNotification type, Utilisateur destinataire);


}
