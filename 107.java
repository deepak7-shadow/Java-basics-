import java.security.MessageDigest;

class Main {
    public static void main(String[] args) {

        try {
            String text = "Hello Java";

            MessageDigest md =
                MessageDigest.getInstance("SHA-256");

            byte[] hash = md.digest(text.getBytes());

            StringBuilder result = new StringBuilder();

            for (byte b : hash) {
                result.append(String.format("%02x", b & 0xff));
            }

            System.out.println("Original: " + text);
            System.out.println("SHA-256: " + result);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
