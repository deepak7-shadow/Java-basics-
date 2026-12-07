import java.util.Scanner;
import java.util.regex.Pattern;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email Address: ");
        String email = sc.nextLine();

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (Pattern.matches(regex, email)) {
            System.out.println("Valid Email Address!");
        } else {
            System.out.println("Invalid Email Address!");
        }

        sc.close();
    }
}
