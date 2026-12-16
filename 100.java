import java.nio.file.*;
import java.nio.file.attribute.*;

class Main {
    public static void main(String[] args) {

        try {
            Path path = Paths.get("student.txt");

            Files.writeString(path, "Java Programming");

            BasicFileAttributes attributes =
                Files.readAttributes(
                    path,
                    BasicFileAttributes.class
                );

            System.out.println(
                "File Name: " + path.getFileName()
            );

            System.out.println(
                "File Exists: " + Files.exists(path)
            );

            System.out.println(
                "File Size: " + attributes.size() + " bytes"
            );

            System.out.println(
                "Is Regular File: " + attributes.isRegularFile()
            );

            System.out.println(
                "Last Modified: " + attributes.lastModifiedTime()
            );

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
