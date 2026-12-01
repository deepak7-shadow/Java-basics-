import java.sql.*;

class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            con.setAutoCommit(false);

            String query =
                "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 100);
            ps.setString(2, "Rahul");
            ps.setInt(3, 21);

            ps.executeUpdate();

            con.commit();

            System.out.println("Transaction Committed!");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Transaction Failed!");
            System.out.println(e.getMessage());
        }
    }
}
