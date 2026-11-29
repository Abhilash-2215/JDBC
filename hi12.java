import java.sql.*;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

class DBConnection {
    static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3030/company",
            "root",
            "123457689121@Abhi-"
        );
    }
}

class Customer {
    private int customerId;
    private String customerName;
    private String phoneNumber;
    private String city;

    Customer(int customerId, String customerName, String phoneNumber, String city) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.city = city;
    }

    int getCustomerId() {
        return customerId;
    }

    String getCustomerName() {
        return customerName;
    }

    String getPhoneNumber() {
        return phoneNumber;
    }

    String getCity() {
        return city;
    }

    void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    void display() {
        System.out.println(customerId + " | " + customerName + " | " +
                           phoneNumber + " | " + city);
    }
}

class CustomerDAO {
    TreeMap<Integer, Customer> getAllCustomers() throws Exception {
        TreeMap<Integer, Customer> customers = new TreeMap<>();

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM customers");

        while (rs.next()) {
            Customer customer = new Customer(
                rs.getInt("customer_id"),
                rs.getString("customer_name"),
                rs.getString("phone_number"),
                rs.getString("city")
            );

            customers.put(customer.getCustomerId(), customer);
        }

        con.close();
        return customers;
    }

    void insertCustomer(Customer customer) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO customers VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, customer.getCustomerId());
        ps.setString(2, customer.getCustomerName());
        ps.setString(3, customer.getPhoneNumber());
        ps.setString(4, customer.getCity());

        ps.executeUpdate();
        con.close();
    }

    boolean updatePhoneNumber(int customerId, String phoneNumber) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE customers SET phone_number = ? WHERE customer_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, phoneNumber);
        ps.setInt(2, customerId);

        int rows = ps.executeUpdate();
        con.close();

        return rows > 0;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        CustomerDAO dao = new CustomerDAO();
        TreeMap<Integer, Customer> customers = dao.getAllCustomers();

        while (true) {
            System.out.println("\n1. Display Customers in ID Order");
            System.out.println("2. Search Customer");
            System.out.println("3. Display First and Last Customer");
            System.out.println("4. Update Phone Number");
            System.out.println("5. Display Using entrySet()");
            System.out.println("6. Display Total Customers");
            System.out.println("7. Add Customer");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                for (Customer customer : customers.values()) {
                    customer.display();
                }

            } else if (choice == 2) {
                System.out.print("Enter Customer ID: ");
                int id = sc.nextInt();

                Customer customer = customers.get(id);

                if (customer != null) {
                    customer.display();
                } else {
                    System.out.println("Customer not found.");
                }

            } else if (choice == 3) {
                if (customers.isEmpty()) {
                    System.out.println("No customers available.");
                } else {
                    System.out.println("First Customer:");
                    customers.get(customers.firstKey()).display();

                    System.out.println("Last Customer:");
                    customers.get(customers.lastKey()).display();
                }

            } else if (choice == 4) {
                System.out.print("Enter Customer ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Phone Number: ");
                String phone = sc.nextLine();

                boolean updated = dao.updatePhoneNumber(id, phone);

                if (updated) {
                    Customer customer = customers.get(id);

                    if (customer != null) {
                        customer.setPhoneNumber(phone);
                    }

                    System.out.println("Phone number updated in database and TreeMap.");
                } else {
                    System.out.println("Customer not found in database.");
                }

            } else if (choice == 5) {
                for (Map.Entry<Integer, Customer> entry : customers.entrySet()) {
                    System.out.print("Key: " + entry.getKey() + " | ");
                    entry.getValue().display();
                }

            } else if (choice == 6) {
                System.out.println("Total Customers: " + customers.size());

            } else if (choice == 7) {
                System.out.print("Customer ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Customer Name: ");
                String name = sc.nextLine();

                System.out.print("Phone Number: ");
                String phone = sc.nextLine();

                System.out.print("City: ");
                String city = sc.nextLine();

                Customer customer = new Customer(id, name, phone, city);
                dao.insertCustomer(customer);
                customers.put(id, customer);

                System.out.println("Customer added to database and TreeMap.");

            } else if (choice == 8) {
                break;
            }
        }

        sc.close();
    }
}