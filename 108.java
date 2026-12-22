import java.net.*;

class Main {
    public static void main(String[] args) {

        try {
            String text = "Java Programming & Coding";

            String encoded =
                URLEncoder.encode(text, "UTF-8");

            String decoded =
                URLDecoder.decode(encoded, "UTF-8");

            System.out.println("Original: " + text);
            System.out.println("Encoded: " + encoded);
            System.out.println("Decoded: " + decoded);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
