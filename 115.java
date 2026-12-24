import java.util.Random;

class Main {
    public static void main(String[] args) {
        Random r = new Random();

        int num = r.nextInt(100) + 1;
        double value = r.nextDouble();

        System.out.println("Random integer: " + num);
        System.out.println("Random decimal: " + value);
    }
}
