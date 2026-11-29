import java.sql.*;
import java.util.LinkedHashSet;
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

class StudentDAO {
    LinkedHashSet<String> getAllStudentNames() throws Exception {
        LinkedHashSet<String> names = new LinkedHashSet<>();

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT student_name FROM students");

        while (rs.next()) {
            names.add(rs.getString("student_name"));
        }

        con.close();
        return names;
    }

    void insertStudent(int id, String name, String department) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO students VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, department);

        ps.executeUpdate();
        con.close();

        System.out.println("Student inserted successfully.");
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        LinkedHashSet<String> names = dao.getAllStudentNames();

        while (true) {
            System.out.println("\n1. Display Student Names");
            System.out.println("2. Search Student Name");
            System.out.println("3. Add Student Name");
            System.out.println("4. Remove Student Name");
            System.out.println("5. Display Total Unique Names");
            System.out.println("6. Add Student to Database");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                for (String name : names) {
                    System.out.println(name);
                }

            } else if (choice == 2) {
                System.out.print("Enter student name: ");
                String name = sc.nextLine();

                if (names.contains(name)) {
                    System.out.println("Student name exists.");
                } else {
                    System.out.println("Student name not found.");
                }

            } else if (choice == 3) {
                System.out.print("Enter student name: ");
                String name = sc.nextLine();

                if (names.add(name)) {
                    System.out.println("Name added.");
                } else {
                    System.out.println("Name already exists.");
                }

            } else if (choice == 4) {
                System.out.print("Enter student name to remove: ");
                String name = sc.nextLine();

                if (names.remove(name)) {
                    System.out.println("Name removed.");
                } else {
                    System.out.println("Name not found.");
                }

            } else if (choice == 5) {
                System.out.println("Total unique names: " + names.size());

            } else if (choice == 6) {
                System.out.print("Student ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Student Name: ");
                String name = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                dao.insertStudent(id, name, department);
                names.add(name);

            } else if (choice == 7) {
                break;
            }
        }

        sc.close();
    }
}