import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
        public static Connection getConnection() {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                String url = "jdbc:mysql://localhost:3306/hotel_db";
                String user = System.getenv("DB_USER");
                String password = System.getenv("DB_PASSWORD");
                Connection con = DriverManager.getConnection(url, user, password);
                System.out.println("Database Connected Successfully");
                return con;
            } catch (Exception e) {
                throw new RuntimeException("Database connection failed", e);
            }
        }
        public static void main(String[] args) {
        DBConnection.getConnection();
    }
    }

