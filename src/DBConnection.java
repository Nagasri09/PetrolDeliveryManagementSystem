import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Connection;

public class DBConnection {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/petrol_delivery",
                    "root",
                    "root123"
            );
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
}
