package Project;
import java.sql.*;

public class ConnectionProvider {
    public static Connection getCon() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Or "com.mysql.jdbc.Driver" for older versions
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel","root","root"
            );
        } catch (Exception e) {
            e.printStackTrace(); // This will help you see what's going wrong
            return null;
        }
    }
}
