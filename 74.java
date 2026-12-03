import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable<Student> {

    int marks;
    String name;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public int compareTo(Student s) {
        return this.marks - s.marks;
    }
}

class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 85));
        students.add(new Student("Deepak", 95));
        students.add(new Student("Arun", 75));

        Collections.sort(students);

        System.out.println("Students Sorted by Marks:");

        for (Student s : students) {
            System.out.println(s.name + " - " + s.marks);
        }
    }
}
