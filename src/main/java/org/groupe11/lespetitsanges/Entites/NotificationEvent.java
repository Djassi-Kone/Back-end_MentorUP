package org.groupe11.lespetitsanges.Entites;

import lombok.Getter;
import org.groupe11.lespetitsanges.Enums.TypeNotification;
import org.springframework.context.ApplicationEvent;

import java.util.Map;

@Getter
public class NotificationEvent extends ApplicationEvent {
    private final Utilisateur destinataire;
    private final TypeNotification type;
    private final String message;
    private final Map<String, Object> payload;

    public NotificationEvent(Object source,
                             Utilisateur destinataire,
                             TypeNotification type,
                             String message,
                             Map<String, Object> payload) {
        super(source);
        this.destinataire = destinataire;
        this.type = type;
        this.message = message;
        this.payload = payload;
    }

    public Utilisateur getDestinataire() {
        return destinataire;
    }

    public TypeNotification getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }
}

