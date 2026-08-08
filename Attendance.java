import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Attendance {

    Scanner sc = new Scanner(System.in);

    public void markAttendance() {

        try {

            Connection con = DatabaseConnection.getConnection();

            System.out.print("Employee ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Date (YYYY-MM-DD) : ");
            String date = sc.nextLine();

            System.out.print("Status (Present/Absent) : ");
            String status = sc.nextLine();

            String sql = "INSERT INTO attendance(emp_id, attendance_date, status) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, date);
            ps.setString(3, status);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Attendance Marked Successfully.");
            else
                System.out.println("Failed.");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        LaaveManagement. applyLeave();
        
    }
}
