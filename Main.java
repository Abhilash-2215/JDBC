import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            EmployeeService service = new EmployeeService();
            boolean running = true;

            while (running) {
                System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
                System.out.println("1. Add Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Employee Details");
                System.out.println("5. Update Employee Salary");
                System.out.println("6. Delete Employee");
                System.out.println("7. Display Employees by Department");
                System.out.println("8. Display Highest Paid Employee");
                System.out.println("9. Display Average Salary");
                System.out.println("10. Exit");
                System.out.print("Enter Your Choice: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input. Enter a number from 1 to 10.");
                    sc.nextLine();
                    continue;
                }

                int choice = sc.nextInt();
                sc.nextLine();

                try {
                    switch (choice) {
                        case 1:
                            System.out.print("Enter name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter department: ");
                            String department = sc.nextLine();
                            System.out.print("Enter email: ");
                            String email = sc.nextLine();
                            System.out.print("Enter salary: ");

                            if (!sc.hasNextDouble()) {
                                System.out.println("Invalid salary.");
                                sc.nextLine();
                                break;
                            }

                            double salary = sc.nextDouble();
                            sc.nextLine();
                            service.addEmployee(new Employee(name, department, email, salary));
                            break;

                        case 2:
                            service.viewAllEmployees();
                            break;

                        case 3:
                            System.out.print("Enter employee ID: ");
                            if (sc.hasNextInt()) {
                                service.searchEmployee(sc.nextInt());
                                sc.nextLine();
                            } else {
                                System.out.println("Invalid employee ID.");
                                sc.nextLine();
                            }
                            break;

                        case 4:
                            System.out.print("Enter employee ID: ");
                            if (!sc.hasNextInt()) {
                                System.out.println("Invalid employee ID.");
                                sc.nextLine();
                                break;
                            }
                            int updateId = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter new name: ");
                            String newName = sc.nextLine();
                            System.out.print("Enter new department: ");
                            String newDepartment = sc.nextLine();
                            System.out.print("Enter new email: ");
                            String newEmail = sc.nextLine();
                            service.updateEmployee(updateId, newName, newDepartment, newEmail);
                            break;

                        case 5:
                            System.out.print("Enter employee ID: ");
                            if (!sc.hasNextInt()) {
                                System.out.println("Invalid employee ID.");
                                sc.nextLine();
                                break;
                            }
                            int salaryId = sc.nextInt();
                            System.out.print("Enter new salary: ");
                            if (!sc.hasNextDouble()) {
                                System.out.println("Invalid salary.");
                                sc.nextLine();
                                break;
                            }
                            double newSalary = sc.nextDouble();
                            sc.nextLine();
                            service.updateSalary(salaryId, newSalary);
                            break;

                        case 6:
                            System.out.print("Enter employee ID: ");
                            if (sc.hasNextInt()) {
                                service.deleteEmployee(sc.nextInt());
                                sc.nextLine();
                            } else {
                                System.out.println("Invalid employee ID.");
                                sc.nextLine();
                            }
                            break;

                        case 7:
                            System.out.print("Enter department: ");
                            service.viewByDepartment(sc.nextLine());
                            break;

                        case 8:
                            service.displayHighestPaidEmployee();
                            break;

                        case 9:
                            service.displayAverageSalary();
                            break;

                        case 10:
                            running = false;
                            System.out.println("Exiting Employee Management System.");
                            break;

                        default:
                            System.out.println("Invalid choice. Enter a number from 1 to 10.");
                    }
                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println("Unable to start application: " + e.getMessage());
        }
    }
}