import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Reports {

    // Employee Report
    public void employeeReport() {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM employees";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== EMPLOYEE REPORT ==========");
            System.out.printf("%-10s %-20s %-20s %-10s\n",
                    "ID", "NAME", "DEPARTMENT", "SALARY");
            System.out.println("------------------------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-10d %-20s %-20s %-10.2f\n",
                        rs.getInt("emp_id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("salary"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Attendance Report
    public void attendanceReport() {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM attendance";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== ATTENDANCE REPORT ==========");
            System.out.printf("%-10s %-15s %-15s %-15s\n",
                    "ATT_ID", "EMP_ID", "DATE", "STATUS");
            System.out.println("------------------------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-10d %-15d %-15s %-15s\n",
                        rs.getInt("attendance_id"),
                        rs.getInt("emp_id"),
                        rs.getString("attendance_date"),
                        rs.getString("status"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
            