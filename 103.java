import java.util.*;

class Main {
    public static void main(String[] args) {

        PriorityQueue<Integer> queue = new PriorityQueue<>();

        queue.add(40);
        queue.add(10);
        queue.add(30);
        queue.add(20);

        System.out.println("Priority Queue: " + queue);

        System.out.println("Highest Priority: " + queue.peek());

        System.out.println("\nRemoving Elements:");

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}
