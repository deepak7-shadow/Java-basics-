import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

class Main {
    public static void main(String[] args) throws Exception {

        AtomicInteger counter = new AtomicInteger(0);

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 5; i++) {

            executor.submit(() -> {

                for (int j = 1; j <= 1000; j++) {
                    counter.incrementAndGet();
                }

            });
        }

        executor.shutdown();

        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Final Counter Value: " + counter.get());
    }
}
