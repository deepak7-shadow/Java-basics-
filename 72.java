enum Day {
    MONDAY, TUESDAY, WEDNESDAY,
    THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

class Main {
    public static void main(String[] args) {

        Day today = Day.WEDNESDAY;

        System.out.println("Today is: " + today);

        if (today == Day.WEDNESDAY) {
            System.out.println("Halfway through the week!");
        }

        System.out.println("\nAll Days:");

        for (Day day : Day.values()) {
            System.out.println(day);
        }
    }
}
