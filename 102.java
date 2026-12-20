import java.util.*;

class Main {
    public static void main(String[] args) {

        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack: " + stack);

        System.out.println("Popped: " + stack.pop());

        System.out.println("Top Element: " + stack.peek());

        System.out.println("Final Stack: " + stack);
    }
}
