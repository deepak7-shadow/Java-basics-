import java.util.Base64;

class Main {
    public static void main(String[] args) {

        String text = "Hello Java";

        String encoded = Base64.getEncoder()
                               .encodeToString(text.getBytes());

        String decoded = new String(
            Base64.getDecoder().decode(encoded)
        );

        System.out.println("Original: " + text);
        System.out.println("Encoded: " + encoded);
        System.out.println("Decoded: " + decoded);
    }
}
