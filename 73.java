class Main {
    public static void main(String[] args) {

        int number = 100;

        Integer obj = Integer.valueOf(number);

        System.out.println("Primitive Value: " + number);
        System.out.println("Wrapper Object: " + obj);

        String value = "250";

        int converted = Integer.parseInt(value);

        System.out.println("Converted String: " + converted);

        double price = 99.50;

        Double doubleObj = price;

        System.out.println("Double Object: " + doubleObj);
    }
}
