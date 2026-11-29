import java.sql.*;
import java.util.HashMap;
import java.util.Map;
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

class Employee {
    private int employeeId;
    private String employeeName;
    private String department;
    private double salary;

    Employee(int employeeId, String employeeName, String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }

    int getEmployeeId() {
        return employeeId;
    }

    String getEmployeeName() {
        return employeeName;
    }

    String getDepartment() {
        return department;
    }

    double getSalary() {
        return salary;
    }

    void setSalary(double salary) {
        this.salary = salary;
    }

    void display() {
        System.out.println(employeeId + " | " + employeeName + " | " +
                           department + " | " + salary);
    }
}

class EmployeeDAO {
    HashMap<Integer, Employee> getAllEmployees() throws Exception {
        HashMap<Integer, Employee> employees = new HashMap<>();
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM employees";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Employee employee = new Employee(
                rs.getInt("employee_id"),
                rs.getString("employee_name"),
                rs.getString("department"),
                rs.getDouble("salary")
            );

            employees.put(employee.getEmployeeId(), employee);
        }

        con.close();
        return employees;
    }

    void insertEmployee(Employee employee) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, employee.getEmployeeId());
        ps.setString(2, employee.getEmployeeName());
        ps.setString(3, employee.getDepartment());
        ps.setDouble(4, employee.getSalary());

        ps.executeUpdate();
        con.close();
    }

    boolean updateSalary(int employeeId, double salary) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, salary);
        ps.setInt(2, employeeId);

        int rows = ps.executeUpdate();
        con.close();

        return rows > 0;
    }

    boolean deleteEmployee(int employeeId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM employees WHERE employee_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, employeeId);

        int rows = ps.executeUpdate();
        con.close();

        return rows > 0;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();
        HashMap<Integer, Employee> employees = dao.getAllEmployees();

        while (true) {
            System.out.println("\n1. Display All Employees");
            System.out.println("2. Search Employee");
            System.out.println("3. Check Employee ID");
            System.out.println("4. Update Salary");
            System.out.println("5. Remove Employee");
            System.out.println("6. Add Employee");
            System.out.println("7. Display by Department");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
                    entry.getValue().display();
                }

            } else if (choice == 2) {
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                Employee employee = employees.get(id);

                if (employee != null) {
                    employee.display();
                } else {
                    System.out.println("Employee not found.");
                }

            } else if (choice == 3) {
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                if (employees.containsKey(id)) {
                    System.out.println("Employee ID exists.");
                } else {
                    System.out.println("Employee ID does not exist.");
                }

            } else if (choice == 4) {
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Salary: ");
                double salary = sc.nextDouble();

                boolean updated = dao.updateSalary(id, salary);

                if (updated) {
                    Employee employee = employees.get(id);

                    if (employee != null) {
                        employee.setSalary(salary);
                    }

                    System.out.println("Salary updated in database and HashMap.");
                } else {
                    System.out.println("Employee not found in database.");
                }

            } else if (choice == 5) {
                System.out.print("Enter Employee ID to remove: ");
                int id = sc.nextInt();

                boolean deleted = dao.deleteEmployee(id);

                if (deleted) {
                    employees.remove(id);
                    System.out.println("Employee removed from database and HashMap.");
                } else {
                    System.out.println("Employee not found in database.");
                }

            } else if (choice == 6) {
                System.out.print("Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Salary: ");
                double salary = sc.nextDouble();

                Employee employee = new Employee(id, name, department, salary);
                dao.insertEmployee(employee);
                employees.put(id, employee);

                System.out.println("Employee added to database and HashMap.");

            } else if (choice == 7) {
                sc.nextLine();
                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                boolean found = false;

                for (Employee employee : employees.values()) {
                    if (employee.getDepartment().equalsIgnoreCase(department)) {
                        employee.display();
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("No employees found in this department.");
                }

            } else if (choice == 8) {
                break;
            }
        }

        sc.close();
    }
}