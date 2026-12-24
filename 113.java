import java.util.regex.*;

class Main {
    public static void main(String[] args) {
        String text = "Java123";

        Pattern p = Pattern.compile("[A-Za-z]+[0-9]+");
        Matcher m = p.matcher(text);

        if (m.matches()) {
            System.out.println("Pattern matched");
        } else {
            System.out.println("Pattern not matched");
        }
    }
}
