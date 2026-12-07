import java.math.BigDecimal;

class Main {
    public static void main(String[] args) {

        BigDecimal num1 = new BigDecimal("10.50");
        BigDecimal num2 = new BigDecimal("20.25");

        BigDecimal sum = num1.add(num2);
        BigDecimal difference = num1.subtract(num2);
        BigDecimal product = num1.multiply(num2);

        System.out.println("First Number: " + num1);
        System.out.println("Second Number: " + num2);

        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + difference);
        System.out.println("Multiplication: " + product);
    }
}
