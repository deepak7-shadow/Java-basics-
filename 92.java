import java.util.concurrent.*;

class Main {
    public static void main(String[] args) {

        CyclicBarrier barrier = new CyclicBarrier(3,
            () -> System.out.println("All players are ready! Game starting...")
        );

        for (int i = 1; i <= 3; i++) {

            int player = i;

            new Thread(() -> {

                try {
                    System.out.println("Player " + player + " is getting ready.");

                    Thread.sleep(player * 500);

                    System.out.println("Player " + player + " reached the barrier.");

                    barrier.await();

                } catch (Exception e) {
                    e.printStackTrace();
                }

            }).start();
        }
    }
}
