import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    static final String URL = "jdbc:mysql://localhost:3306/hr_management";
    static final String USER = "root";
    static final String PASSWORD = "";

    public static Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}