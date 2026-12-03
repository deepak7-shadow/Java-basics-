import java.io.*;

class Student implements Serializable {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Main {
    public static void main(String[] args) {

        try {
            Student s1 = new Student(101, "Deepak");

            // Serialization
            FileOutputStream file =
                new FileOutputStream("student.txt");

            ObjectOutputStream out =
                new ObjectOutputStream(file);

            out.writeObject(s1);

            out.close();
            file.close();

            System.out.println("Object Serialized Successfully!");

            // Deserialization
            FileInputStream input =
                new FileInputStream("student.txt");

            ObjectInputStream in =
                new ObjectInputStream(input);

            Student s2 = (Student) in.readObject();

            System.out.println("\nStudent Details:");
            System.out.println("ID: " + s2.id);
            System.out.println("Name: " + s2.name);

            in.close();
            input.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
