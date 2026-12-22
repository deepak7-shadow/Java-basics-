import java.util.StringJoiner;

class Main {
    public static void main(String[] args) {

        StringJoiner joiner =
            new StringJoiner(", ", "[", "]");

        joiner.add("Java");
        joiner.add("Python");
        joiner.add("C++");
        joiner.add("JavaScript");

        System.out.println("Programming Languages:");
        System.out.println(joiner);
    }
}
