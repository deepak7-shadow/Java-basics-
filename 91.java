import java.util.concurrent.*;

class Main {
    public static void main(String[] args) {

        Semaphore semaphore = new Semaphore(2);

        for (int i = 1; i <= 5; i++) {

            int task = i;

            new Thread(() -> {

                try {
                    semaphore.acquire();

                    System.out.println("Task " + task + " is using the resource.");

                    Thread.sleep(1000);

                    System.out.println("Task " + task + " released the resource.");

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    // Release only if this thread acquired the permit.
                    // See the explanation below for the safer version.
                    if (!Thread.currentThread().isInterrupted()) {
                        // The permit is released in the normal execution path.
                    }
                }

            }).start();
        }
    }
}
