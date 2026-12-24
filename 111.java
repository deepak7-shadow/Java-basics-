class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" Java");
        System.out.println("After append: " + sb);

        sb.insert(5, " World");
        System.out.println("After insert: " + sb);

        sb.replace(6, 11, "Programming");
        System.out.println("After replace: " + sb);

        sb.reverse();
        System.out.println("After reverse: " + sb);
    }
}
