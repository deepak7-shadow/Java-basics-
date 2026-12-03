import java.time.LocalDate;
import java.time.LocalTime;

class Main {
    public static void main(String[] args) {

        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();

        System.out.println("Current Date: " + date);
        System.out.println("Current Time: " + time);

        System.out.println("Year: " + date.getYear());
        System.out.println("Month: " + date.getMonth());
        System.out.println("Day: " + date.getDayOfMonth());
    }
}
