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

            DatabaseMetaData db = con.getMetaData();

            System.out.println("Database Information");

            System.out.println(
                "Database Name: " + db.getDatabaseProductName()
            );

            System.out.println(
                "Database Version: " + db.getDatabaseProductVersion()
            );

            System.out.println(
                "Driver Name: " + db.getDriverName()
            );

            System.out.println(
                "Driver Version: " + db.getDriverVersion()
            );

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
