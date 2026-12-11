import java.util.concurrent.*;

class Main {
    public static void main(String[] args) {

        ConcurrentHashMap<Integer, String> students =
            new ConcurrentHashMap<>();

        students.put(1, "Deepak");
        students.put(2, "Rahul");
        students.put(3, "Arun");

        System.out.println("Student Records:");

        students.forEach((id, name) ->
            System.out.println(id + " : " + name)
        );

        students.put(4, "Kiran");

        System.out.println("\nAfter Adding New Student:");
        System.out.println(students);

        students.remove(2);

        System.out.println("\nAfter Removing Student:");
        System.out.println(students);
    }
}
