package service;

import model.Notification;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class NotificationService {
    private static final double FAILURE_RATE = 0.3;     // fake provider fails 30% of the time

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
        executor.submit(() -> sendWithRetry(notification));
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

    private void sendWithRetry(Notification notification) {
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                deliver(notification);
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

    // Fake send: just prints; a real system would call the email / SMS / push provider here
    private void deliver(Notification notification) {
        if (Math.random() < FAILURE_RATE) {
            throw new RuntimeException(notification.getType() + " provider unavailable");
        }
        System.out.println(notification.getType() + " sent to " + notification.getRecipient().getUserId()
                + ": " + notification.getMessage());
    }
}
