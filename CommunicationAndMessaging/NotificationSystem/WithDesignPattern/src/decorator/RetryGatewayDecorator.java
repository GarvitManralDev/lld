package decorator;

import model.Notification;
import model.Recipient;
import strategy.NotificationGateway;

// Decorator: wraps any gateway and adds retry, without changing the gateway itself
public class RetryGatewayDecorator implements NotificationGateway {
    private final NotificationGateway gateway;      // the gateway being wrapped
    private final int maxAttempts;
    private final long retryDelayMillis;

    public RetryGatewayDecorator(NotificationGateway gateway, int maxAttempts, long retryDelayMillis) {
        this.gateway = gateway;
        this.maxAttempts = maxAttempts;
        this.retryDelayMillis = retryDelayMillis;
    }

    @Override
    public boolean canSend(Recipient recipient) {
        return gateway.canSend(recipient);          // nothing to add, just pass it through
    }

    @Override
    public void send(Notification notification) {
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                gateway.send(notification);         // the real send
                return;
            } catch (RuntimeException e) {
                System.out.println("attempt " + attempt + " failed: " + e.getMessage());
                if (attempt == maxAttempts) {
                    System.out.println("giving up after " + maxAttempts + " attempts");
                    return;
                }
                try {
                    Thread.sleep(retryDelayMillis);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }
}
