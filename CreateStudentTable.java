import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// Create a Database Table
public class CreateStudentTable {
    static final String URL = "jdbc:mysql://localhost:3306/college_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        String sql = "CREATE TABLE IF NOT EXISTS Student (" +
                     "student_id INT PRIMARY KEY, " +
                     "name VARCHAR(50), " +
                     "address VARCHAR(100), " +
                     "faculty VARCHAR(50))";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = con.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("Student table created successfully.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
