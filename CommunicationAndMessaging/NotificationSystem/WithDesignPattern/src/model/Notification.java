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

    // private: the only way to make a Notification is through the Builder
    private Notification(Builder builder) {
        if (builder.recipient == null || builder.type == null) {
            throw new IllegalArgumentException("recipient and type are required");
        }
        if (builder.message == null || builder.message.isBlank()) {
            throw new IllegalArgumentException("message is required");
        }
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.recipient = builder.recipient;
        this.type = builder.type;
        this.subject = builder.subject;
        this.message = builder.message;
    }

    // Builder: required fields in the constructor, optional ones added by name
    public static class Builder {
        private final Recipient recipient;
        private final NotificationType type;
        private final String message;
        private String subject = null;

        public Builder(Recipient recipient, NotificationType type, String message) {
            this.recipient = recipient;
            this.type = type;
            this.message = message;
        }

        public Builder addSubject(String subject) {
            this.subject = subject;
            return this;
        }

        public Notification build() {
            return new Notification(this);
        }
    }

    public String getId() { return id; }
    public Recipient getRecipient() { return recipient; }
    public NotificationType getType() { return type; }
    public String getSubject() { return subject; }
    public String getMessage() { return message; }
}
