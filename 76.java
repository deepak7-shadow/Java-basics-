import java.math.BigInteger;

class Main {
    public static void main(String[] args) {

        BigInteger num1 = new BigInteger("12345678901234567890");
        BigInteger num2 = new BigInteger("98765432109876543210");

        BigInteger sum = num1.add(num2);
        BigInteger product = num1.multiply(num2);

        System.out.println("First Number: " + num1);
        System.out.println("Second Number: " + num2);

        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);
    }
}
