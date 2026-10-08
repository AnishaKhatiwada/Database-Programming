import java.sql.*;

public class ViewStudents {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/college_db",
                "root",
                "0000"
            );

            Statement stmt = con.createStatement();

            String sql = "SELECT * FROM Student";

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("student_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("address") + " | " +
                    rs.getString("faculty")
                );
            }

            con.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}