import java.util.concurrent.*;

class Main {
    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            int sum = 0;

            for (int i = 1; i <= 10; i++) {
                sum += i;
            }

            return sum;
        };

        Future<Integer> result = executor.submit(task);

        System.out.println("Sum: " + result.get());

        executor.shutdown();
    }
}
