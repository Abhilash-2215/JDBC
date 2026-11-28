public class EmployeeService {
    
}
import java.sql.SQLException;

public class EmployeeService {
    private EmployeeDAO dao;

    public EmployeeService() throws SQLException {
        dao = new EmployeeDAO();
    }

    public void addEmployee(Employee employee) throws SQLException {
        if (employee.getName().isBlank() || employee.getDepartment().isBlank()
                || employee.getEmail().isBlank() || employee.getSalary() < 0) {
            System.out.println("Invalid employee details.");
            return;
        }

        if (dao.addEmployee(employee)) {
            System.out.println("Employee added successfully.");
        } else {
            System.out.println("Employee could not be added.");
        }
    }

    public void viewAllEmployees() throws SQLException {
        dao.viewAllEmployees();
    }

    public void searchEmployee(int id) throws SQLException {
        Employee employee = dao.searchEmployee(id);

        if (employee == null) {
            System.out.println("Employee not found.");
        } else {
            System.out.println("Employee ID: " + employee.getEmployeeId());
            System.out.println("Name: " + employee.getName());
            System.out.println("Department: " + employee.getDepartment());
            System.out.println("Email: " + employee.getEmail());
            System.out.println("Salary: " + employee.getSalary());
        }
    }

    public void updateEmployee(int id, String name, String department, String email) throws SQLException {
        if (name.isBlank() || department.isBlank() || email.isBlank()) {
            System.out.println("Invalid employee details.");
            return;
        }

        if (dao.updateEmployee(id, name, department, email)) {
            System.out.println("Employee details updated successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void updateSalary(int id, double salary) throws SQLException {
        if (salary < 0) {
            System.out.println("Salary cannot be negative.");
            return;
        }

        if (dao.updateSalary(id, salary)) {
            System.out.println("Salary updated successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void deleteEmployee(int id) throws SQLException {
        if (dao.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void viewByDepartment(String department) throws SQLException {
        dao.viewByDepartment(department);
    }

    public void displayHighestPaidEmployee() throws SQLException {
        dao.displayHighestPaidEmployee();
    }

    public void displayAverageSalary() throws SQLException {
        System.out.printf("Average Salary: %.2f%n", dao.getAverageSalary());
    }
}