import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

// Insert records using PreparedStatement with user input
public class PreparedInsert {
    static final String URL = "jdbc:mysql://localhost:3307/college_db";
    static final String USER = "root";
    static final String PASSWORD = "0000";
    public static void main(String[] args) {
        String sql = "INSERT INTO Student (student_id, name, address, faculty) VALUES (?, ?, ?, ?)";

        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            System.out.print("Enter Faculty: ");
            String faculty = sc.nextLine();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, address);
            ps.setString(4, faculty);

            ps.executeUpdate();
            System.out.println("Student inserted successfully.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
