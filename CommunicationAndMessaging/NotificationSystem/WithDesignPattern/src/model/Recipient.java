package model;

public class Recipient {
    private final String userId;
    private final String email;
    private final String phoneNumber;
    // "Address" of this app on one device, issued by Apple (APNs) / Google (FCM)
    // when the user allows notifications; changes on reinstall, null if notifications are off
    private final String pushToken;

    public Recipient(String userId, String email, String phoneNumber, String pushToken) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("userId is required");
        }
        this.userId = userId;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.pushToken = pushToken;
    }

    public String getUserId() { return userId; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getPushToken() { return pushToken; }
}
