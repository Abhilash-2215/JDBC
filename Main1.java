import java.sql.*;
import java.util.Scanner;

class Student {
    private int studentId;
    private String studentName;
    private int age;
    private String department;
    private String email;

    public Student(int studentId, String studentName, int age,
                   String department, String email) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.department = department;
        this.email = email;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

class DBConnection {
    private static final String URL =
            "jdbc:mysql://localhost:3030/college";

    private static final String USER = "root";
    private static final String PASSWORD = "123457689121@Abhi-";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

class StudentDAO {

    public void insertStudent(Student s) {
        String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getDepartment());
            ps.setString(5, s.getEmail());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student inserted successfully!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayStudents() {
        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n----- Student Details -----");

            while (rs.next()) {
                System.out.println("Student ID: "
                        + rs.getInt("studentId"));

                System.out.println("Student Name: "
                        + rs.getString("studentName"));

                System.out.println("Age: "
                        + rs.getInt("age"));

                System.out.println("Department: "
                        + rs.getString("department"));

                System.out.println("Email: "
                        + rs.getString("email"));

                System.out.println("--------------------------");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        Student s = new Student(
                id, name, age, department, email
        );

        dao.insertStudent(s);
        dao.displayStudents();

        sc.close();
    }
}