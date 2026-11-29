import java.sql.*;
import java.util.*;

public class EmployeeSalaryRanking {

    static Scanner sc = new Scanner(System.in);

    static TreeMap<Integer, Double> salaries = new TreeMap<>();

    static Connection con;

    public static void main(String[] args) throws Exception {

        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3030/company",
            "root",
            "123457689121@Abhi-"
        );

        retrieveEmployees();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE SALARY MANAGEMENT =====");
            System.out.println("1. Display salaries in ascending employee ID");
            System.out.println("2. Search employee salary");
            System.out.println("3. Display highest and lowest salary");
            System.out.println("4. Calculate average salary");
            System.out.println("5. Display employees earning above 50000");
            System.out.println("6. Update employee salary");
            System.out.println("7. Display all salary records");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayAscending();
                    break;

                case 2:
                    searchSalary();
                    break;

                case 3:
                    displayHighestLowest();
                    break;

                case 4:
                    calculateAverage();
                    break;

                case 5:
                    displayAbove50000();
                    break;

                case 6:
                    updateSalary();
                    break;

                case 7:
                    displayAll();
                    break;

                case 8:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        con.close();
        sc.close();
    }

    // Retrieve employee records from MySQL
    static void retrieveEmployees() throws SQLException {

        String query = "SELECT employee_id, salary FROM employees";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            int id = rs.getInt("employee_id");
            double salary = rs.getDouble("salary");

            salaries.put(id, salary);
        }

        rs.close();
        st.close();

        System.out.println("Employee records retrieved successfully!");
    }

    // Display salaries in ascending employee ID order
    static void displayAscending() {

        System.out.println("\nEmployee ID\tSalary");

        for (Map.Entry<Integer, Double> entry : salaries.entrySet()) {
            System.out.println(
                entry.getKey() + "\t\t" + entry.getValue()
            );
        }
    }

    // Search for a particular employee's salary
    static void searchSalary() {

        System.out.print("Enter employee ID: ");
        int id = sc.nextInt();

        if (salaries.containsKey(id)) {
            System.out.println(
                "Employee Salary: " + salaries.get(id)
            );
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Display highest and lowest salary
    static void displayHighestLowest() {

        if (salaries.isEmpty()) {
            System.out.println("No employee records available.");
            return;
        }

        double highest = Collections.max(salaries.values());
        double lowest = Collections.min(salaries.values());

        System.out.println("Highest Salary: " + highest);
        System.out.println("Lowest Salary: " + lowest);
    }

    // Calculate average salary using collection values
    static void calculateAverage() {

        if (salaries.isEmpty()) {
            System.out.println("No employee records available.");
            return;
        }

        double total = 0;

        for (double salary : salaries.values()) {
            total += salary;
        }

        double average = total / salaries.size();

        System.out.println("Average Salary: " + average);
    }

    // Display employees earning above 50000
    static void displayAbove50000() {

        System.out.println("\nEmployees earning above 50000:");

        for (Map.Entry<Integer, Double> entry : salaries.entrySet()) {

            if (entry.getValue() > 50000) {
                System.out.println(
                    "Employee ID: " + entry.getKey()
                    + ", Salary: " + entry.getValue()
                );
            }
        }
    }

    // Update salary in MySQL and TreeMap
    static void updateSalary() throws SQLException {

        System.out.print("Enter employee ID: ");
        int id = sc.nextInt();

        if (!salaries.containsKey(id)) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.print("Enter new salary: ");
        double newSalary = sc.nextDouble();

        String query =
            "UPDATE employees SET salary = ? WHERE employee_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, newSalary);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            salaries.put(id, newSalary);

            System.out.println("Salary updated successfully!");
        } else {
            System.out.println("Salary update failed!");
        }

        ps.close();
    }

    // Display all employee salary records
    static void displayAll() {

        System.out.println("\nAll Employee Salary Records:");

        for (Map.Entry<Integer, Double> entry : salaries.entrySet()) {
            System.out.println(
                "Employee ID: " + entry.getKey()
                + ", Salary: " + entry.getValue()
            );
        }
    }
}