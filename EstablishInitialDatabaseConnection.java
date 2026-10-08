import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class EstablishInitialDatabaseConnection {
    static final String URL = "jdbc:mysql://localhost:3307/college_db";
    static final String USER = "root";
    static final String PASSWORD = "0000";
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected successfully.");

            con.close();
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}
