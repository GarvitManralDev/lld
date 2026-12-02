package enums;

public enum NotificationType {
    EMAIL,      // to the user's inbox, needs an email address
    SMS,        // text message over the mobile network, needs a phone number
    PUSH        // app pop-up on the lock screen / notification bar, needs a push token
}
