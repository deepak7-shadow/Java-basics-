class SharedData {

    boolean available = false;

    synchronized void produce() {

        System.out.println("Producer is producing data.");

        available = true;

        notify();

    }

    synchronized void consume() {

        try {

            while (!available) {
                wait();
            }

            System.out.println("Consumer received the data.");

            available = false;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Main {
    public static void main(String[] args) {

        SharedData data = new SharedData();

        Thread consumer = new Thread(() -> data.consume());

        Thread producer = new Thread(() -> data.produce());

        consumer.start();
        producer.start();
    }
}
