import java.sql.*;
import java.util.Scanner;

class Customer {
    private int customerId;
    private String customerName;
    private String email;

    Customer(int id, String name, String email) {
        customerId = id;
        customerName = name;
        this.email = email;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setCustomerName(String name) {
        customerName = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

class Product {
    private int productId;
    private String productName;
    private double price;

    Product(int id, String name, double price) {
        productId = id;
        productName = name;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

class Order {
    private int orderId;
    private Customer customer;
    private Product product;
    private int quantity;

    Order(int id, Customer customer, Product product, int quantity) {
        orderId = id;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return product.getPrice() * quantity;
    }
}

class DBConnection {
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3030/shopping",
                "root",
                "123457689121@Abhi-"
        );
    }
}

class OrderDAO {

    void insertCustomer(Customer c) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO customers VALUES (?, ?, ?)"
        );

        ps.setInt(1, c.getCustomerId());
        ps.setString(2, c.getCustomerName());
        ps.setString(3, c.getEmail());

        ps.executeUpdate();

        System.out.println("Customer added");

        ps.close();
        con.close();
    }

    void insertProduct(Product p) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO products VALUES (?, ?, ?)"
        );

        ps.setInt(1, p.getProductId());
        ps.setString(2, p.getProductName());
        ps.setDouble(3, p.getPrice());

        ps.executeUpdate();

        System.out.println("Product added");

        ps.close();
        con.close();
    }

    void insertOrder(Order o) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO orders VALUES (?, ?, ?, ?, ?)"
        );

        ps.setInt(1, o.getOrderId());
        ps.setInt(2, o.getCustomer().getCustomerId());
        ps.setInt(3, o.getProduct().getProductId());
        ps.setInt(4, o.getQuantity());
        ps.setDouble(5, o.getTotalAmount());

        ps.executeUpdate();

        System.out.println("Order placed successfully");

        ps.close();
        con.close();
    }

    void displayOrders() throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT c.customerName, p.productName, " +
                "o.quantity, o.totalAmount " +
                "FROM orders o " +
                "JOIN customers c ON o.customerId = c.customerId " +
                "JOIN products p ON o.productId = p.productId"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("Customer: " +
                    rs.getString("customerName"));

            System.out.println("Product: " +
                    rs.getString("productName"));

            System.out.println("Quantity: " +
                    rs.getInt("quantity"));

            System.out.println("Total Amount: " +
                    rs.getDouble("totalAmount"));

            System.out.println("--------------------");
        }

        rs.close();
        ps.close();
        con.close();
    }
}

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        OrderDAO dao = new OrderDAO();

        System.out.println("1. Add Customer");
        System.out.println("2. Add Product");
        System.out.println("3. Place Order");
        System.out.println("4. Display Orders");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            Customer c = new Customer(id, name, email);
            dao.insertCustomer(c);

        } else if (choice == 2) {
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            Product p = new Product(id, name, price);
            dao.insertProduct(p);

        } else if (choice == 3) {
            System.out.print("Enter Order ID: ");
            int orderId = sc.nextInt();

            System.out.print("Enter Customer ID: ");
            int customerId = sc.nextInt();

            System.out.print("Enter Customer Name: ");
            sc.nextLine();
            String customerName = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Product ID: ");
            int productId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String productName = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();

            Customer c = new Customer(customerId, customerName, email);
            Product p = new Product(productId, productName, price);

            Order o = new Order(orderId, c, p, quantity);

            dao.insertOrder(o);

        } else if (choice == 4) {
            dao.displayOrders();

        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}