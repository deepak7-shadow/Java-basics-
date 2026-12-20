import java.util.*;

class Main {
    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(103, "Arun");
        students.put(101, "Deepak");
        students.put(104, "Rahul");
        students.put(102, "Kiran");

        System.out.println("Student Records:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\nFirst Key: " + students.firstKey());

        System.out.println("Last Key: " + students.lastKey());
    }
}
