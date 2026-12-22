import java.text.NumberFormat;
import java.util.Locale;

class Main {
    public static void main(String[] args) {

        double amount = 125000.75;

        NumberFormat currency =
            NumberFormat.getCurrencyInstance(
                new Locale("en", "IN")
            );

        NumberFormat number =
            NumberFormat.getNumberInstance(
                new Locale("en", "IN")
            );

        System.out.println("Currency: " + currency.format(amount));

        System.out.println("Number: " + number.format(amount));
    }
}
