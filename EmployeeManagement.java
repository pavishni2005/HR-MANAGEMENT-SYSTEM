import java.sql.*;
import java.util.Scanner;

public class EmployeeManagement {

    Scanner sc = new Scanner(System.in);

    public void addEmployee() {

        try {

            Connection con = DatabaseConnection.getConnection();

            System.out.print("Employee ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Employee Name : ");
            String name = sc.nextLine();

            System.out.print("Department : ");
            String dept = sc.nextLine();

            System.out.print("Salary : ");
            double salary = sc.nextDouble();

            String sql = "INSERT INTO employees(emp_id,name,department,salary) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, dept);
            ps.setDouble(4, salary);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Employee Added Successfully!");
            else
                System.out.println("Failed!");

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
        Attendance.markAttendance();

    }
}
