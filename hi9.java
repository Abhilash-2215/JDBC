import java.sql.*;
import java.util.ArrayList;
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

class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int age;
    private double marks;

    Student(int studentId, String studentName, String department, int age, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
        this.marks = marks;
    }

    int getStudentId() {
        return studentId;
    }

    String getStudentName() {
        return studentName;
    }

    String getDepartment() {
        return department;
    }

    int getAge() {
        return age;
    }

    double getMarks() {
        return marks;
    }

    void setMarks(double marks) {
        this.marks = marks;
    }

    void display() {
        System.out.println(studentId + " | " + studentName + " | " +
                           department + " | " + age + " | " + marks);
    }
}

class StudentDAO {
    ArrayList<Student> getAllStudents() throws Exception {
        ArrayList<Student> students = new ArrayList<>();
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM students";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Student student = new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("department"),
                rs.getInt("age"),
                rs.getDouble("marks")
            );

            students.add(student);
        }

        con.close();
        return students;
    }

    void insertStudent(Student student) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, student.getStudentId());
        ps.setString(2, student.getStudentName());
        ps.setString(3, student.getDepartment());
        ps.setInt(4, student.getAge());
        ps.setDouble(5, student.getMarks());

        ps.executeUpdate();
        con.close();
    }

    boolean updateMarks(int studentId, double marks) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE students SET marks = ? WHERE student_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, marks);
        ps.setInt(2, studentId);

        int rows = ps.executeUpdate();
        con.close();

        return rows > 0;
    }

    boolean deleteStudent(int studentId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM students WHERE student_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, studentId);

        int rows = ps.executeUpdate();
        con.close();

        return rows > 0;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        ArrayList<Student> students = dao.getAllStudents();

        while (true) {
            System.out.println("\n1. Display All Students");
            System.out.println("2. Search Student by ID");
            System.out.println("3. Display by Department");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Add Student");
            System.out.println("7. Display Total Students");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                for (Student student : students) {
                    student.display();
                }

            } else if (choice == 2) {
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                boolean found = false;

                for (Student student : students) {
                    if (student.getStudentId() == id) {
                        student.display();
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Student not found.");
                }

            } else if (choice == 3) {
                sc.nextLine();
                System.out.print("Enter Department: ");
                String department = sc.nextLine();
                boolean found = false;

                for (Student student : students) {
                    if (student.getDepartment().equalsIgnoreCase(department)) {
                        student.display();
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("No students found in this department.");
                }

            } else if (choice == 4) {
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Marks: ");
                double marks = sc.nextDouble();

                boolean updated = dao.updateMarks(id, marks);

                if (updated) {
                    for (Student student : students) {
                        if (student.getStudentId() == id) {
                            student.setMarks(marks);
                            break;
                        }
                    }
                    System.out.println("Marks updated in database and ArrayList.");
                } else {
                    System.out.println("Student not found in database.");
                }

            } else if (choice == 5) {
                System.out.print("Enter Student ID to delete: ");
                int id = sc.nextInt();

                boolean deleted = dao.deleteStudent(id);

                if (deleted) {
                    students.removeIf(student -> student.getStudentId() == id);
                    System.out.println("Student deleted from database and ArrayList.");
                } else {
                    System.out.println("Student not found in database.");
                }

            } else if (choice == 6) {
                System.out.print("Student ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Student Name: ");
                String name = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();

                System.out.print("Marks: ");
                double marks = sc.nextDouble();

                Student student = new Student(id, name, department, age, marks);
                dao.insertStudent(student);
                students.add(student);

                System.out.println("Student added to database and ArrayList.");

            } else if (choice == 7) {
                System.out.println("Total Students: " + students.size());

            } else if (choice == 8) {
                break;
            }
        }

        sc.close();
    }
}