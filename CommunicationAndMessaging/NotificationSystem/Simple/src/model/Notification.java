package model;

import enums.NotificationType;

import java.util.UUID;

// One message, to one recipient, over one channel
public class Notification {
    private final String id;
    private final Recipient recipient;
    private final NotificationType type;
    private final String subject;       // optional
    private final String message;       // required

    public Notification(Recipient recipient, NotificationType type, String subject, String message) {
        if (recipient == null || type == null) {
            throw new IllegalArgumentException("recipient and type are required");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("message is required");
        }
        // Fail fast: retrying can't fix a missing email / phone / token
        if (!hasContactFor(recipient, type)) {
            throw new IllegalArgumentException("user " + recipient.getUserId() + " has no contact for " + type);
        }
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.recipient = recipient;
        this.type = type;
        this.subject = subject;
        this.message = message;
    }

    private static boolean hasContactFor(Recipient recipient, NotificationType type) {
        switch (type) {
            case EMAIL:
                return recipient.getEmail() != null;          // email needs an email address
            case SMS:
                return recipient.getPhoneNumber() != null;    // SMS needs a phone number
            case PUSH:
                return recipient.getPushToken() != null;      // PUSH needs a push token
            default:
                return false;                                 // unknown channel
        }
    }

    public String getId() { return id; }
    public Recipient getRecipient() { return recipient; }
    public NotificationType getType() { return type; }
    public String getSubject() { return subject; }
    public String getMessage() { return message; }
}
