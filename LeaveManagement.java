import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class LeaveManagement {

    Scanner sc = new Scanner(System.in);

    public void applyLeave() {

        try {

            Connection con = DatabaseConnection.getConnection();

            System.out.println("\n==================================");
            System.out.println("       LEAVE MANAGEMENT");
            System.out.println("==================================");

            System.out.print("Employee ID : ");
            int empId = sc.nextInt();
            sc.nextLine();

            System.out.print("Leave Date (YYYY-MM-DD) : ");
            String leaveDate = sc.nextLine();

            System.out.print("Reason : ");
            String reason = sc.nextLine();

            System.out.println("\nSelect Leave Status");
            System.out.println("1. Pending");
            System.out.println("2. Approved");
            System.out.println("3. Rejected");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            String status;

            switch (choice) {
                case 1:
                    status = "Pending";
                    break;

                case 2:
                    status = "Approved";
                    break;

                case 3:
                    status = "Rejected";
                    break;

                default:
                    status = "Pending";
                    System.out.println("Invalid Choice! Default Status = Pending");
            }

            String sql = "INSERT INTO leave_management (emp_id, leave_date, reason, status) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, empId);
            ps.setString(2, leaveDate);
            ps.setString(3, reason);
            ps.setString(4, status);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\n==================================");
                System.out.println("Leave Applied Successfully!");
                System.out.println("Employee ID : " + empId);
                System.out.println("Leave Date : " + leaveDate);
                System.out.println("Reason     : " + reason);
                System.out.println("Status     : " + status);
                System.out.println("==================================");
            } else {
                System.out.println("Failed to Apply Leave!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}