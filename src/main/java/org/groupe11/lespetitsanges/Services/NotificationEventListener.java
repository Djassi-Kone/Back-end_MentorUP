package org.groupe11.lespetitsanges.Services;

import org.groupe11.lespetitsanges.Entites.NotificationEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import static com.fasterxml.jackson.databind.type.LogicalType.Map;

@Service
public class NotificationEventListener {

    @Autowired
    private NotificationService notificationService;

    public NotificationEventListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @EventListener
    public void onNotificationEvent(NotificationEvent event) {
        notificationService.envoyerNotification(
                event.getDestinataire(),
                event.getType(),
                event.getMessage(),
                event.getPayload()
        );
    }

    public NotificationService getNotificationService() {
        return notificationService;
    }

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
}

