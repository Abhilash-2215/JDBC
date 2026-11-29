import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3030/company",
            "root",
            "123457689121@Abhi-"
        );
    }
}

class Department {
    private int departmentId;
    private String departmentName;

    Department(int departmentId, String departmentName) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    int getDepartmentId() {
        return departmentId;
    }

    String getDepartmentName() {
        return departmentName;
    }
}

class Employee {
    private int employeeId;
    private String employeeName;
    private double salary;
    private Department department;

    Employee(int employeeId, String employeeName, double salary, Department department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
        this.department = department;
    }

    int getEmployeeId() {
        return employeeId;
    }

    String getEmployeeName() {
        return employeeName;
    }

    double getSalary() {
        return salary;
    }

    Department getDepartment() {
        return department;
    }

    double calculateBonus() {
        return 0;
    }

    String getRole() {
        return "Employee";
    }
}

class Developer extends Employee {
    Developer(int id, String name, double salary, Department department) {
        super(id, name, salary, department);
    }

    @Override
    double calculateBonus() {
        return getSalary() * 0.10;
    }

    @Override
    String getRole() {
        return "Developer";
    }
}

class Tester extends Employee {
    Tester(int id, String name, double salary, Department department) {
        super(id, name, salary, department);
    }

    @Override
    double calculateBonus() {
        return getSalary() * 0.08;
    }

    @Override
    String getRole() {
        return "Tester";
    }
}

class Manager extends Employee {
    Manager(int id, String name, double salary, Department department) {
        super(id, name, salary, department);
    }

    @Override
    double calculateBonus() {
        return getSalary() * 0.15;
    }

    @Override
    String getRole() {
        return "Manager";
    }
}

class EmployeeDAO {
    void insertEmployee(Employee employee) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, employee.getEmployeeId());
        ps.setString(2, employee.getEmployeeName());
        ps.setDouble(3, employee.getSalary());
        ps.setString(4, employee.getRole());
        ps.setInt(5, employee.getDepartment().getDepartmentId());

        ps.executeUpdate();
        System.out.println("Employee inserted successfully.");

        con.close();
    }

    void displayDepartmentWise() throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT d.departmentName, e.employeeId, e.employeeName, e.role, e.salary " +
                     "FROM employees e JOIN departments d " +
                     "ON e.departmentId = d.departmentId " +
                     "ORDER BY d.departmentName";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                rs.getString("departmentName") + " | " +
                rs.getInt("employeeId") + " | " +
                rs.getString("employeeName") + " | " +
                rs.getString("role") + " | " +
                rs.getDouble("salary")
            );
        }

        con.close();
    }

    void searchEmployee(int employeeId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM employees WHERE employeeId = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, employeeId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("ID: " + rs.getInt("employeeId"));
            System.out.println("Name: " + rs.getString("employeeName"));
            System.out.println("Salary: " + rs.getDouble("salary"));
            System.out.println("Role: " + rs.getString("role"));
            System.out.println("Department ID: " + rs.getInt("departmentId"));
        } else {
            System.out.println("Employee not found.");
        }

        con.close();
    }

    void displayEmployeesWithDepartments() throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT e.employeeName, d.departmentName " +
                     "FROM employees e JOIN departments d " +
                     "ON e.departmentId = d.departmentId";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                rs.getString("employeeName") + " - " +
                rs.getString("departmentName")
            );
        }

        con.close();
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. Display Employees Department-wise");
            System.out.println("3. Search Employee");
            System.out.println("4. Display Employee and Department Names");
            System.out.println("5. Calculate Bonus");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Salary: ");
                double salary = sc.nextDouble();

                System.out.print("Department ID: ");
                int departmentId = sc.nextInt();
                sc.nextLine();

                System.out.print("Department Name: ");
                String departmentName = sc.nextLine();

                Department department = new Department(departmentId, departmentName);

                System.out.println("1. Developer  2. Tester  3. Manager");
                System.out.print("Choose role: ");
                int role = sc.nextInt();

                Employee employee;

                if (role == 1) {
                    employee = new Developer(id, name, salary, department);
                } else if (role == 2) {
                    employee = new Tester(id, name, salary, department);
                } else {
                    employee = new Manager(id, name, salary, department);
                }

                dao.insertEmployee(employee);

            } else if (choice == 2) {
                dao.displayDepartmentWise();

            } else if (choice == 3) {
                System.out.print("Enter employee ID: ");
                int id = sc.nextInt();
                dao.searchEmployee(id);

            } else if (choice == 4) {
                dao.displayEmployeesWithDepartments();

            } else if (choice == 5) {
                System.out.print("Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Salary: ");
                double salary = sc.nextDouble();

                System.out.print("Department ID: ");
                int departmentId = sc.nextInt();

                Department department = new Department(departmentId, "");

                System.out.println("1. Developer  2. Tester  3. Manager");
                System.out.print("Choose role: ");
                int role = sc.nextInt();

                Employee employee;

                if (role == 1) {
                    employee = new Developer(id, name, salary, department);
                } else if (role == 2) {
                    employee = new Tester(id, name, salary, department);
                } else {
                    employee = new Manager(id, name, salary, department);
                }

                System.out.println("Bonus: " + employee.calculateBonus());

            } else if (choice == 6) {
                break;
            }
        }

        sc.close();
    }
}