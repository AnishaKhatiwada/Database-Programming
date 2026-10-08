import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// Insert Student Records into the Database
public class InsertStudents {
    static final String URL = "jdbc:mysql://localhost:3307/college_db";
    static final String USER = "root";
    static final String PASSWORD = "0000";

    public static void main(String[] args) {
        String sql = "INSERT INTO Student (student_id, name, address, faculty) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 101);
            ps.setString(2, "Hazel");
            ps.setString(3, "Kathmandu");
            ps.setString(4, "MIT");
            ps.executeUpdate();

            ps.setInt(1, 102);
            ps.setString(2, "Sam");
            ps.setString(3, "Pokhara");
            ps.setString(4, "BCA");
            ps.executeUpdate();

            ps.setInt(1, 103);
            ps.setString(2, "Sita");
            ps.setString(3, "Lalitpur");
            ps.setString(4, "BIM");
            ps.executeUpdate();

            System.out.println("Three student records inserted successfully.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
