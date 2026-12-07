import java.util.Optional;

class Main {
    public static void main(String[] args) {

        String name = "Deepak";

        Optional<String> optionalName = Optional.ofNullable(name);

        if (optionalName.isPresent()) {
            System.out.println("Name: " + optionalName.get());
        } else {
            System.out.println("Name Not Available");
        }

        String result = optionalName.orElse("Unknown");

        System.out.println("Result: " + result);
    }
}
