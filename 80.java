import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.util.Properties;

class Main {
    public static void main(String[] args) {

        Properties properties = new Properties();

        try {
            // Store properties
            properties.setProperty("username", "Deepak");
            properties.setProperty("language", "Java");
            properties.setProperty("level", "Beginner");

            FileOutputStream output =
                new FileOutputStream("config.properties");

            properties.store(output, "Application Settings");
            output.close();

            System.out.println("Properties Saved Successfully!");

            // Read properties
            FileInputStream input =
                new FileInputStream("config.properties");

            Properties loadedProperties = new Properties();
            loadedProperties.load(input);

            input.close();

            System.out.println("\nApplication Settings:");

            System.out.println(
                "Username: " +
                loadedProperties.getProperty("username")
            );

            System.out.println(
                "Language: " +
                loadedProperties.getProperty("language")
            );

            System.out.println(
                "Level: " +
                loadedProperties.getProperty("level")
            );

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
