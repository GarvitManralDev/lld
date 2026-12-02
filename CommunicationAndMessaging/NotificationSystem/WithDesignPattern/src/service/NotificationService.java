package service;

import decorator.RetryGatewayDecorator;
import factory.NotificationFactory;
import model.Notification;
import strategy.NotificationGateway;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class NotificationService {
    private final ExecutorService executor;
    private final int maxAttempts;
    private final long retryDelayMillis;

    public NotificationService(int poolSize) {
        this.executor = Executors.newFixedThreadPool(poolSize);
        this.maxAttempts = 3;
        this.retryDelayMillis = 500;
    }

    // Hands the work to the thread pool and returns straight away
    public void sendNotification(Notification notification) {
        if (notification == null) {
            throw new IllegalArgumentException("notification is null");
        }
        NotificationGateway gateway = new RetryGatewayDecorator(        // wrap the channel's gateway with retry
                NotificationFactory.getGateway(notification.getType()), maxAttempts, retryDelayMillis);
        // Fail fast: retrying can't fix a missing email / phone / token
        if (!gateway.canSend(notification.getRecipient())) {
            throw new IllegalArgumentException("user " + notification.getRecipient().getUserId()
                    + " has no contact for " + notification.getType());
        }
        executor.submit(() -> gateway.send(notification));
    }

    // Lets queued notifications finish, then stops the pool
    public void shutdown() {
        executor.shutdown();                                        // 1. stop taking new jobs; queued ones still run
        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) { // 2. wait up to 10 sec for them to finish
                executor.shutdownNow();                             // 3. still not done -> force stop (safety net)
            }
        } catch (InterruptedException e) {                          // main was interrupted while waiting
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
