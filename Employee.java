public class Employee {
    private int employeeId;
    private String name;
    private String department;
    private String email;
    private double salary;

    public Employee(int employeeId, String name, String department, String email, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.email = email;
        this.salary = salary;
    }

    public Employee(String name, String department, String email, double salary) {
        this.name = name;
        this.department = department;
        this.email = email;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public double getSalary() {
        return salary;
    }
}