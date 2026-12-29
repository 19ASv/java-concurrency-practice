package concurrency;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ThreadLocalExample {
    private static final ThreadLocal<String> USER_CONTEXT = ThreadLocal.withInitial(() -> "Guest");

    public static void main(String[] args) throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        for (int i = 0; i < 15; i++) {
            final int userId = i;
            executorService.submit(() -> {
                try {
                    USER_CONTEXT.set("User-" + userId);
                    System.out.println(Thread.currentThread().getName() + " | " + USER_CONTEXT.get() + " | " + LocalDateTime.now());
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    USER_CONTEXT.remove();
                }
            });
        }

        executorService.shutdown();
        executorService.awaitTermination(5, TimeUnit.SECONDS);
    }
}
