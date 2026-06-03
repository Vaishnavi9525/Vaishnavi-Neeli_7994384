import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

class StudentDAO {

    // Database details
    String url = "jdbc:mysql://localhost:3306/studentdb";
    String username = "root";
    String password = "password";

    // Method to insert student
    void insertStudent(int id, String name, int age) {

        String query = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection con = DriverManager.getConnection(url, username, password);

            // Create PreparedStatement
            PreparedStatement ps = con.prepareStatement(query);

            // Set values
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);

            // Execute query
            int rows = ps.executeUpdate();

            System.out.println(rows + " record inserted successfully.");

            // Close resources
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    // Method to update student age
    void updateStudent(int id, int newAge) {

        String query = "UPDATE students SET age = ? WHERE id = ?";

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection con = DriverManager.getConnection(url, username, password);

            // Create PreparedStatement
            PreparedStatement ps = con.prepareStatement(query);

            // Set values
            ps.setInt(1, newAge);
            ps.setInt(2, id);

            // Execute update
            int rows = ps.executeUpdate();

            System.out.println(rows + " record updated successfully.");

            // Close resources
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // Insert student
        dao.insertStudent(4, "Anjali", 23);

        // Update student age
        dao.updateStudent(4, 24);
    }
}
