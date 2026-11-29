import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
    public static Connection getConnection() {
        String url = "jdbc:mysql://localhost:3306/inventory";
        String username = "root";
        String password = "root";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected successfully");
            return con;
        } catch (Exception e) {
            System.out.println("Failed to connect!!!!!!");
            return null;
        }
    }
}