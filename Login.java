import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Login {

    public boolean login() {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("      HR MANAGEMENT SYSTEM");
        System.out.println("====================================");
        System.out.println("             LOGIN");
        System.out.println("====================================");

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        try {

            Connection con = DatabaseConnection.getConnection();

            if (con == null) {
                System.out.println("Database Connection Failed!");
                return false;
            }

            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n====================================");
                System.out.println("Login Successful!");
                System.out.println("Welcome " + rs.getString("username"));
                System.out.println("Role : " + rs.getString("role"));
                System.out.println("====================================");

                return true;

            } else {

                System.out.println("\nInvalid Username or Password!");
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        EmployeeManagement.addEmployee();
    }
}