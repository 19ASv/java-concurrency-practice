package concurrency;

import java.util.concurrent.*;

public class CallableFutureDemo {
    private final ExecutorService executor = Executors.newFixedThreadPool(3);

    public void executeTask(Runnable task) {
        executor.execute(task);
    }

    public <T> Future<T> submitTask(Callable<T> task) {
        return executor.submit(task);
    }

    public void shutdown() {
        executor.shutdown();
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CallableFutureDemo demo = new CallableFutureDemo();

        demo.executeTask(() -> System.out.println("Runnable task executed"));

        Future<String> fastResult = demo.submitTask(() -> "Fast callable completed");
        Future<String> slowResult = demo.submitTask(() -> {
            Thread.sleep(500);
            return Thread.currentThread().getName() + ": Slow callable completed";
        });

        Thread.sleep(100);

        System.out.println("Fast task status: " + (fastResult.isDone() ? fastResult.get() : "Still running"));
        System.out.println("Slow task status: " + (slowResult.isDone() ? slowResult.get() : "Still running"));

        System.out.println("Final slow result: " + slowResult.get());

        demo.shutdown();
    }
}

