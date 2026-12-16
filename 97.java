import java.io.File;

class Main {
    public static void main(String[] args) {

        File folder = new File(".");

        String[] files = folder.list();

        if (files != null) {

            System.out.println("Files and Folders:");

            for (String name : files) {
                System.out.println(name);
            }

        } else {
            System.out.println("Unable to access directory.");
        }
    }
}
