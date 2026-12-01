import java.sql.*;

class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "your_password";

        String query = "SELECT COUNT(*) AS total FROM students";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {
                System.out.println(
                    "Total Students: " + rs.getInt("total")
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
