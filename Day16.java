import java.sql.*;
import java.util.Scanner;

public class Day16 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3030/college";
        String username = "root";
        String password = "123457689121@Abhi-";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);
            Statement st = con.createStatement();

            String createTable = "CREATE TABLE IF NOT EXISTS attendance (" +
                    "attendance_id INT PRIMARY KEY, student_id INT, " +
                    "student_name VARCHAR(100), total_classes INT, " +
                    "attended_classes INT, attendance_percentage DOUBLE)";

            st.executeUpdate(createTable);

            String insert = "INSERT IGNORE INTO attendance VALUES " +
                    "(1, 101, 'Abhi', 100, 95, 95.0)," +
                    "(2, 102, 'Ravi', 100, 70, 70.0)," +
                    "(3, 103, 'Sita', 100, 85, 85.0)," +
                    "(4, 104, 'Kiran', 100, 60, 60.0)," +
                    "(5, 105, 'Priya', 100, 92, 92.0)," +
                    "(6, 106, 'Rahul', 100, 75, 75.0)," +
                    "(7, 107, 'Anu', 100, 98, 98.0)," +
                    "(8, 108, 'Vijay', 100, 80, 80.0)," +
                    "(9, 109, 'Meena', 100, 65, 65.0)," +
                    "(10, 110, 'Arjun', 100, 90, 90.0)";

            st.executeUpdate(insert);

            int choice;

            do {
                System.out.println("\n1. Insert Attendance");
                System.out.println("2. Display All Attendance Records");
                System.out.println("3. Search Attendance by Student ID");
                System.out.println("4. Calculate Attendance Percentage");
                System.out.println("5. Update Attendance After New Class");
                System.out.println("6. Display Students Below 75%");
                System.out.println("7. Display Students Above 90%");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Attendance ID: ");
                        int attendanceId = sc.nextInt();

                        System.out.print("Enter Student ID: ");
                        int studentId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Total Classes: ");
                        int total = sc.nextInt();

                        System.out.print("Enter Attended Classes: ");
                        int attended = sc.nextInt();

                        double percentage = (attended * 100.0) / total;

                        String insertQuery = "INSERT INTO attendance VALUES (?, ?, ?, ?, ?, ?)";
                        PreparedStatement ps = con.prepareStatement(insertQuery);

                        ps.setInt(1, attendanceId);
                        ps.setInt(2, studentId);
                        ps.setString(3, name);
                        ps.setInt(4, total);
                        ps.setInt(5, attended);
                        ps.setDouble(6, percentage);

                        ps.executeUpdate();
                        System.out.println("Attendance inserted successfully.");
                        ps.close();
                        break;

                    case 2:
                        displayAttendance(con);
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery = "SELECT * FROM attendance WHERE student_id = ?";
                        PreparedStatement ps2 = con.prepareStatement(searchQuery);
                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Student ID: " + rs2.getInt("student_id"));
                            System.out.println("Student Name: " + rs2.getString("student_name"));
                            System.out.println("Total Classes: " + rs2.getInt("total_classes"));
                            System.out.println("Attended Classes: " + rs2.getInt("attended_classes"));
                            System.out.println("Attendance Percentage: " + rs2.getDouble("attendance_percentage") + "%");
                        } else {
                            System.out.println("Student attendance record not found.");
                        }

                        rs2.close();
                        ps2.close();
                        break;

                    case 4:
                        String percentageQuery = "SELECT student_id, student_name, " +
                                "(attended_classes * 100.0 / total_classes) AS percentage FROM attendance";

                        ResultSet rs3 = st.executeQuery(percentageQuery);

                        System.out.println("\nStudent ID\tName\tPercentage");

                        while (rs3.next()) {
                            System.out.println(rs3.getInt("student_id") + "\t\t" +
                                    rs3.getString("student_name") + "\t" +
                                    rs3.getDouble("percentage") + "%");
                        }

                        rs3.close();
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Was the student present? (1 for Yes, 0 for No): ");
                        int present = sc.nextInt();

                        String updateQuery;

                        if (present == 1) {
                            updateQuery = "UPDATE attendance SET total_classes = total_classes + 1, " +
                                    "attended_classes = attended_classes + 1, " +
                                    "attendance_percentage = ((attended_classes + 1) * 100.0) / " +
                                    "(total_classes + 1) WHERE student_id = ?";
                        } else {
                            updateQuery = "UPDATE attendance SET total_classes = total_classes + 1, " +
                                    "attendance_percentage = (attended_classes * 100.0) / " +
                                    "(total_classes + 1) WHERE student_id = ?";
                        }

                        PreparedStatement ps3 = con.prepareStatement(updateQuery);
                        ps3.setInt(1, updateId);

                        int rows = ps3.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Attendance updated successfully.");
                        } else {
                            System.out.println("Student ID not found.");
                        }

                        ps3.close();
                        break;

                    case 6:
                        String belowQuery = "SELECT * FROM attendance WHERE attendance_percentage < 75";
                        ResultSet rs4 = st.executeQuery(belowQuery);

                        System.out.println("\nStudents Below 75% Attendance:");

                        while (rs4.next()) {
                            System.out.println(rs4.getInt("student_id") + "\t" +
                                    rs4.getString("student_name") + "\t" +
                                    rs4.getDouble("attendance_percentage") + "%");
                        }

                        rs4.close();
                        break;

                    case 7:
                        String aboveQuery = "SELECT * FROM attendance WHERE attendance_percentage > 90";
                        ResultSet rs5 = st.executeQuery(aboveQuery);

                        System.out.println("\nStudents Above 90% Attendance:");

                        while (rs5.next()) {
                            System.out.println(rs5.getInt("student_id") + "\t" +
                                    rs5.getString("student_name") + "\t" +
                                    rs5.getDouble("attendance_percentage") + "%");
                        }

                        rs5.close();
                        break;

                    case 8:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 8);

            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }

    static void displayAttendance(Connection con) throws SQLException {
        String query = "SELECT * FROM attendance";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\nID\tStudent ID\tName\tTotal\tAttended\tPercentage");

        while (rs.next()) {
            System.out.println(rs.getInt("attendance_id") + "\t" +
                    rs.getInt("student_id") + "\t\t" +
                    rs.getString("student_name") + "\t" +
                    rs.getInt("total_classes") + "\t" +
                    rs.getInt("attended_classes") + "\t\t" +
                    rs.getDouble("attendance_percentage") + "%");
        }

        rs.close();
        st.close();
    }
}