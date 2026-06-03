import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

class JDBCConnection {
    public static void main(String[] args) {

        // Database URL
        String url = "jdbc:mysql://localhost:3306/studentdb";

        // Database credentials
        String username = "root";
        String password = "karthik123";

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            // Create statement
            Statement stmt = con.createStatement();

            // Execute SELECT query
            String query = "SELECT * FROM students";

            ResultSet rs = stmt.executeQuery(query);

            // Display records
            System.out.println("\nStudent Records:");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                System.out.println(id + " | " + name + " | " + age);
            }

            // Close resources
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {

            // Handle exceptions
            System.out.println("Error: " + e.getMessage());
        }
    }
}