import java.sql.*;

public class CreateStudentTable {
    static final String URL = "jdbc:mysql://localhost:3307/college_db";
    static final String USER = "root";
    static final String PASSWORD = "0000";

    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            Statement stmt = con.createStatement();

            String sql = "CREATE TABLE Student (" +
                         "student_id INT PRIMARY KEY, " +
                         "name VARCHAR(50), " +
                         "address VARCHAR(100), " +
                         "faculty VARCHAR(50))";

            stmt.executeUpdate(sql);

            System.out.println("Table created successfully.");

            con.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}