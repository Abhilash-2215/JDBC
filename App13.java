import java.sql.*;
import java.util.Scanner;

public class App13 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3030/college";
        String username = "root";
        String password = "13457689121@Abhi-";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            Statement st = con.createStatement();

            String createTable = "CREATE TABLE IF NOT EXISTS students (" +
                    "student_id INT PRIMARY KEY, " +
                    "student_name VARCHAR(50), " +
                    "department VARCHAR(30), " +
                    "status VARCHAR(20))";

            st.executeUpdate(createTable);

            String insert = "INSERT IGNORE INTO students VALUES " +
                    "(101, 'Abhi', 'CSE', 'Active')," +
                    "(102, 'Ravi', 'ECE', 'Inactive')," +
                    "(103, 'Sita', 'CSE', 'Active')," +
                    "(104, 'Kiran', 'IT', 'Inactive')," +
                    "(105, 'Priya', 'ECE', 'Active')," +
                    "(106, 'Rahul', 'CSE', 'Inactive')," +
                    "(107, 'Anu', 'IT', 'Active')," +
                    "(108, 'Vijay', 'ECE', 'Inactive')," +
                    "(109, 'Meena', 'CSE', 'Active')," +
                    "(110, 'Arjun', 'IT', 'Inactive')";

            st.executeUpdate(insert);

            System.out.println("All Student Records:");
            displayStudents(con);

            System.out.print("Enter Student ID to delete:");
            int id = sc.nextInt();

            String delete = "DELETE FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(delete);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student record deleted successfully.");
            } else {
                System.out.println("No record was deleted. Student ID not found.");
            }

            System.out.println("\nRemaining Student Records:");
            displayStudents(con);

            ps.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }

    static void displayStudents(Connection con) throws SQLException {

        String query = "SELECT * FROM students";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("ID\tName\tDepartment\tStatus");

        while (rs.next()) {
            System.out.println(
                rs.getInt("student_id") + "\t" +
                rs.getString("student_name") + "\t" +
                rs.getString("department") + "\t" +
                rs.getString("status")
            );
        }

        rs.close();
        st.close();
    }
}