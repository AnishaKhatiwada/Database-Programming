import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteStudent {
    static final String URL = "jdbc:mysql://localhost:3307/college_db";
    static final String USER = "root";
    static final String PASSWORD = "0000";

    public static void main(String[] args) {
        String sql = "DELETE FROM Student WHERE student_id = ?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 102);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record deleted successfully.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
