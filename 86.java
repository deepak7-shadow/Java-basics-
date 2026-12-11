import java.util.concurrent.*;

class Main {
    public static void main(String[] args) {

        CompletableFuture<Integer> future =
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Calculating...");
                return 10 + 20;
            });

        future.thenAccept(result ->
            System.out.println("Result: " + result)
        );

        future.join();
    }
}
