import java.util.concurrent.*;

class Main {
    public static void main(String[] args) throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(3);

        for (int i = 1; i <= 3; i++) {

            int task = i;

            new Thread(() -> {

                System.out.println("Task " + task + " completed");

                latch.countDown();

            }).start();
        }

        latch.await();

        System.out.println("All tasks completed!");
    }
}
