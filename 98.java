import java.nio.file.*;

class Main {
    public static void main(String[] args) {

        try {
            Path source = Paths.get("original.txt");

            Path destination = Paths.get("copy.txt");

            Files.writeString(source, "This is the original file.");

            Files.copy(
                source,
                destination,
                StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("File copied successfully!");

            System.out.println(
                "Copied Content: " + Files.readString(destination)
            );

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
