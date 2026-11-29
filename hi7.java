import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3030/college",
            "root",
            "123457689121@Abhi-"
        );
    }
}

class StudentResult {
    private int resultId;
    private int studentId;
    private String studentName;
    private String subject;
    private int marks;
    private String result;

    StudentResult(int resultId, int studentId, String studentName,
                  String subject, int marks, String result) {
        this.resultId = resultId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.result = result;
    }

    int getResultId() {
        return resultId;
    }

    int getStudentId() {
        return studentId;
    }

    String getStudentName() {
        return studentName;
    }

    String getSubject() {
        return subject;
    }

    int getMarks() {
        return marks;
    }

    String getResult() {
        return result;
    }
}

interface ResultOperations {
    void insertResult(StudentResult student) throws Exception;
    void retrieveByStudentId(int studentId) throws Exception;
    void updateMarks(int resultId, int marks) throws Exception;
}

class ResultDAO implements ResultOperations {
    public void insertResult(StudentResult student) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO exam_results VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, student.getResultId());
        ps.setInt(2, student.getStudentId());
        ps.setString(3, student.getStudentName());
        ps.setString(4, student.getSubject());
        ps.setInt(5, student.getMarks());
        ps.setString(6, student.getResult());

        ps.executeUpdate();
        System.out.println("Result inserted successfully.");

        con.close();
    }

    public void retrieveByStudentId(int studentId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM exam_results WHERE studentId = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                "Result ID: " + rs.getInt("resultId") +
                ", Student ID: " + rs.getInt("studentId") +
                ", Name: " + rs.getString("studentName") +
                ", Subject: " + rs.getString("subject") +
                ", Marks: " + rs.getInt("marks") +
                ", Result: " + rs.getString("result")
            );
        }

        con.close();
    }

    public void updateMarks(int resultId, int marks) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE exam_results SET marks = ?, result = ? WHERE resultId = ?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, marks);
        ps.setString(2, marks >= 40 ? "Pass" : "Fail");
        ps.setInt(3, resultId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Marks updated successfully.");
        } else {
            System.out.println("Result ID not found.");
        }

        con.close();
    }

    void displayAbove80() throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM exam_results WHERE marks > 80";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                rs.getString("studentName") + " | " +
                rs.getString("subject") + " | " +
                rs.getInt("marks")
            );
        }

        con.close();
    }

    void displayAverageMarks() throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT AVG(marks) AS averageMarks FROM exam_results";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            System.out.println("Average Marks: " + rs.getDouble("averageMarks"));
        }

        con.close();
    }

    void displayHighestMarks() throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT MAX(marks) AS highestMarks FROM exam_results";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            System.out.println("Highest Marks: " + rs.getInt("highestMarks"));
        }

        con.close();
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ResultDAO dao = new ResultDAO();

        while (true) {
            System.out.println("\n1. Insert Result");
            System.out.println("2. Retrieve Results by Student ID");
            System.out.println("3. Update Marks");
            System.out.println("4. Display Students Scoring Above 80");
            System.out.println("5. Calculate Average Marks");
            System.out.println("6. Display Highest Marks");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Result ID: ");
                int resultId = sc.nextInt();

                System.out.print("Student ID: ");
                int studentId = sc.nextInt();
                sc.nextLine();

                System.out.print("Student Name: ");
                String name = sc.nextLine();

                System.out.print("Subject: ");
                String subject = sc.nextLine();

                System.out.print("Marks: ");
                int marks = sc.nextInt();

                String result = marks >= 40 ? "Pass" : "Fail";

                StudentResult student = new StudentResult(
                    resultId, studentId, name, subject, marks, result
                );

                dao.insertResult(student);

            } else if (choice == 2) {
                System.out.print("Enter Student ID: ");
                int studentId = sc.nextInt();
                dao.retrieveByStudentId(studentId);

            } else if (choice == 3) {
                System.out.print("Enter Result ID: ");
                int resultId = sc.nextInt();

                System.out.print("Enter New Marks: ");
                int marks = sc.nextInt();

                dao.updateMarks(resultId, marks);

            } else if (choice == 4) {
                dao.displayAbove80();

            } else if (choice == 5) {
                dao.displayAverageMarks();

            } else if (choice == 6) {
                dao.displayHighestMarks();

            } else if (choice == 7) {
                break;
            }
        }

        sc.close();
    }
}