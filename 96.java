import java.nio.file.*;

class Main {
    public static void main(String[] args) {

        try {
            Path path = Paths.get("student.txt");

            String data = "Welcome to Java NIO File Handling!";

            Files.writeString(path, data);

            System.out.println("Data written successfully.");

            String content = Files.readString(path);

            System.out.println("File Content: " + content);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
