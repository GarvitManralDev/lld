package factory;

import enums.NotificationType;
import strategy.EmailGateway;
import strategy.NotificationGateway;
import strategy.PushGateway;
import strategy.SmsGateway;

import java.util.Map;

// Factory: the only place that knows which gateway class belongs to which type
public class NotificationFactory {
    // Gateways have no state, so one shared object per type is created once and reused
    private static final Map<NotificationType, NotificationGateway> gateways = Map.of(
            NotificationType.EMAIL, new EmailGateway(),
            NotificationType.SMS, new SmsGateway(),
            NotificationType.PUSH, new PushGateway()
    );

    public static NotificationGateway getGateway(NotificationType type) {
        NotificationGateway gateway = gateways.get(type);
        if (gateway == null) {
            throw new IllegalArgumentException("No gateway for " + type);
        }
        return gateway;
    }
}
