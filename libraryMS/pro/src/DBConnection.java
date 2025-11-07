import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection conn = null;

        try {
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db",
                "root",
                "Tg87@smhrt"   // <-- change this
            );
            System.out.println(" Connected to Database");
        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
        }

        return conn;
    }
}
