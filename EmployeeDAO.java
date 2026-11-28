import java.sql.*;

public class EmployeeDAO {
    public EmployeeDAO() throws SQLException {
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement()) {
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS employees (" +
                    "employee_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "department VARCHAR(50) NOT NULL, " +
                    "email VARCHAR(100) UNIQUE, " +
                    "salary DECIMAL(10,2) NOT NULL)");
        }
    }

    public boolean addEmployee(Employee e) throws SQLException {
        String sql = "INSERT INTO employees (name, department, email, salary) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setString(3, e.getEmail());
            ps.setDouble(4, e.getSalary());
            return ps.executeUpdate() > 0;
        }
    }

    public void viewAllEmployees() throws SQLException {
        String sql = "SELECT * FROM employees ORDER BY employee_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            displayEmployees(rs);
        }
    }

    public Employee searchEmployee(int id) throws SQLException {
        String sql = "SELECT * FROM employees WHERE employee_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Employee(rs.getInt("employee_id"), rs.getString("name"),
                            rs.getString("department"), rs.getString("email"),
                            rs.getDouble("salary"));
                }
            }
        }
        return null;
    }

    public boolean updateEmployee(int id, String name, String department, String email) throws SQLException {
        String sql = "UPDATE employees SET name = ?, department = ?, email = ? WHERE employee_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, department);
            ps.setString(3, email);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateSalary(int id, double salary) throws SQLException {
        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, salary);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE employee_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public void viewByDepartment(String department) throws SQLException {
        String sql = "SELECT * FROM employees WHERE department = ? ORDER BY employee_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, department);
            try (ResultSet rs = ps.executeQuery()) {
                displayEmployees(rs);
            }
        }
    }

    public void displayHighestPaidEmployee() throws SQLException {
        String sql = "SELECT * FROM employees WHERE salary = (SELECT MAX(salary) FROM employees)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            displayEmployees(rs);
        }
    }

    public double getAverageSalary() throws SQLException {
        String sql = "SELECT AVG(salary) AS average_salary FROM employees";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble("average_salary");
            }
        }
        return 0;
    }

    private void displayEmployees(ResultSet rs) throws SQLException {
        boolean found = false;
        System.out.printf("%-5s %-20s %-15s %-25s %-12s%n",
                "ID", "Name", "Department", "Email", "Salary");

        while (rs.next()) {
            found = true;
            System.out.printf("%-5d %-20s %-15s %-25s %-12.2f%n",
                    rs.getInt("employee_id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("email"),
                    rs.getDouble("salary"));
        }

        if (!found) {
            System.out.println("No employees found.");
        }
    }
}