import java.sql.*;

class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "your_password";

        String query =
            "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);
            ps.setString(2, "Arun");
            ps.setInt(3, 20);
            ps.addBatch();

            ps.setInt(1, 102);
            ps.setString(2, "Kiran");
            ps.setInt(3, 22);
            ps.addBatch();

            ps.setInt(1, 103);
            ps.setString(2, "Priya");
            ps.setInt(3, 21);
            ps.addBatch();

            int[] results = ps.executeBatch();

            System.out.println(
                results.length + " records processed successfully!"
            );

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
