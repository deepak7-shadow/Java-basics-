import java.util.concurrent.*;

class Main {
    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++) {

            int task = i;

            executor.submit(() -> {
                System.out.println("Executing Task " + task);
            });
        }

        executor.shutdown();
    }
}
