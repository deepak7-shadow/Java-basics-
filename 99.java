import java.io.*;
import java.util.zip.*;

class Main {
    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("data.txt");

            writer.write("Welcome to Java ZIP File Handling!");

            writer.close();

            FileInputStream input =
                new FileInputStream("data.txt");

            FileOutputStream output =
                new FileOutputStream("archive.zip");

            ZipOutputStream zip =
                new ZipOutputStream(output);

            ZipEntry entry = new ZipEntry("data.txt");

            zip.putNextEntry(entry);

            byte[] buffer = new byte[1024];

            int length;

            while ((length = input.read(buffer)) > 0) {
                zip.write(buffer, 0, length);
            }

            zip.closeEntry();

            zip.close();
            input.close();

            System.out.println("ZIP file created successfully!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
