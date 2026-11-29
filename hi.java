import java.sql.*;
import java.util.Scanner;

class Employee {
    private int employeeId;
    private String employeeName;
    private String designation;
    private double salary;
    private String department;

    Employee(int id, String name, String designation,
             double salary, String department) {
        this.employeeId = id;
        this.employeeName = name;
        this.designation = designation;
        this.salary = salary;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

class DBConnection {
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3030/company",
                "root",
                "123457689121@Abhi-"
        );
    }
}

class EmployeeDAO {

    void insertEmployee(Employee e) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO employees VALUES (?, ?, ?, ?, ?)"
        );

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setString(3, e.getDesignation());
        ps.setDouble(4, e.getSalary());
        ps.setString(5, e.getDepartment());

        ps.executeUpdate();

        System.out.println("Employee inserted successfully");

        con.close();
        ps.close();
    }

    void searchEmployee(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM employees WHERE employeeId = ?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Name: " + rs.getString("employeeName"));
            System.out.println("Salary: " + rs.getDouble("salary"));
        } else {
            System.out.println("Employee not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    void updateSalary(int id, double salary) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "UPDATE employees SET salary = ? WHERE employeeId = ?"
        );

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        ps.executeUpdate();

        System.out.println("Salary updated");

        ps.close();
        con.close();

        searchEmployee(id);
    }

    void updateSalary(int id, double percentage) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "UPDATE employees SET salary = salary + salary * ? / 100 WHERE employeeId = ?"
        );

        ps.setDouble(1, percentage);
        ps.setInt(2, id);

        ps.executeUpdate();

        System.out.println("Salary incremented");

        ps.close();
        con.close();

        searchEmployee(id);
    }
}

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        System.out.println("1. Insert Employee");
        System.out.println("2. Search Employee");
        System.out.println("3. Update Salary");
        System.out.println("4. Increment Salary");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            Employee e = new Employee(
                    id, name, designation, salary, department
            );

            dao.insertEmployee(e);

        } else if (choice == 2) {
            System.out.print("Enter Employee ID: ");
            dao.searchEmployee(sc.nextInt());

        } else if (choice == 3) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            dao.updateSalary(id, salary);

        } else if (choice == 4) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Increment Percentage: ");
            double percentage = sc.nextDouble();

            dao.updateSalary(id, percentage);
        }

        sc.close();
    }
}