import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) {
        String str = "Java is easy to learn";

        StringTokenizer st = new StringTokenizer(str);

        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }
    }
}
