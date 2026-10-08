import java.sql.*;

public class UpdateStudent {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/college_db",
                "root",
                "0000"
            );

            String sql = "UPDATE Student SET address = ? WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Bhaktapur");
            ps.setInt(2, 101);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record updated.");

            con.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}