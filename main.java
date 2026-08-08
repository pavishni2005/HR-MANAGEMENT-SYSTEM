import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Login login = new Login();

        // Login Check
        if (login.login()) {

            Scanner sc = new Scanner(System.in);

            EmployeeManagement emp = new EmployeeManagement();
            Attendance attendance = new Attendance();
            LeaveManagement leave = new LeaveManagement();
            Reports report = new Reports();

            while (true) {

                System.out.println("\n====================================");
                System.out.println("      HR MANAGEMENT SYSTEM");
                System.out.println("====================================");
                System.out.println("1. Employee Management");
                System.out.println("2. Attendance");
                System.out.println("3. Leave Management");
                System.out.println("4. Employee Report");
                System.out.println("5. Attendance Report");
                System.out.println("6. Exit");
                System.out.println("====================================");

                System.out.print("Enter Your Choice : ");

                int choice = sc.nextInt();

                switch (choice) {

    case 1:
        emp.addEmployee();
        break;

    case 2:
        attendance.markAttendance();
        break;

    case 3:
        leave.applyLeave();
        break;

    case 4:
        report.employeeReport();
        break;

    case 5:
        report.attendanceReport();
        break;

    case 6:
        System.out.println("Thank You for Using HR Management System!");
        System.exit(0);
        break;

    default:
        System.out.println("Invalid Choice!");
}