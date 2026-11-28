import java.sql.*;
import java.util.Scanner;

public class App20 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3030/college";
        String user = "root";
        String password = "123457689121@Abhi-";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement();
             Scanner sc = new Scanner(System.in)) {

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS customers (" +
                    "customer_id INT PRIMARY KEY, " +
                    "customer_name VARCHAR(50), " +
                    "city VARCHAR(50))");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS products (" +
                    "product_id INT PRIMARY KEY, " +
                    "product_name VARCHAR(50), " +
                    "price DECIMAL(10,2))");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS orders (" +
                    "order_id INT PRIMARY KEY, " +
                    "customer_id INT, " +
                    "product_id INT, " +
                    "quantity INT, " +
                    "total_amount DECIMAL(10,2), " +
                    "FOREIGN KEY (customer_id) REFERENCES customers(customer_id), " +
                    "FOREIGN KEY (product_id) REFERENCES products(product_id))");

            String customerQuery = "INSERT IGNORE INTO customers VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(customerQuery)) {
                ps.setInt(1, 1);
                ps.setString(2, "Ravi");
                ps.setString(3, "Hyderabad");
                ps.executeUpdate();

                ps.setInt(1, 2);
                ps.setString(2, "Priya");
                ps.setString(3, "Vijayawada");
                ps.executeUpdate();

                ps.setInt(1, 3);
                ps.setString(2, "Kiran");
                ps.setString(3, "Guntur");
                ps.executeUpdate();

                ps.setInt(1, 4);
                ps.setString(2, "Anu");
                ps.setString(3, "Warangal");
                ps.executeUpdate();
            }

            String productQuery = "INSERT IGNORE INTO products VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(productQuery)) {
                ps.setInt(1, 101);
                ps.setString(2, "Laptop");
                ps.setDouble(3, 55000);
                ps.executeUpdate();

                ps.setInt(1, 102);
                ps.setString(2, "Headphones");
                ps.setDouble(3, 1500);
                ps.executeUpdate();

                ps.setInt(1, 103);
                ps.setString(2, "Keyboard");
                ps.setDouble(3, 800);
                ps.executeUpdate();
            }

            String orderQuery = "INSERT IGNORE INTO orders VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(orderQuery)) {
                ps.setInt(1, 1001);
                ps.setInt(2, 1);
                ps.setInt(3, 101);
                ps.setInt(4, 1);
                ps.setDouble(5, 55000);
                ps.executeUpdate();

                ps.setInt(1, 1002);
                ps.setInt(2, 1);
                ps.setInt(3, 102);
                ps.setInt(4, 2);
                ps.setDouble(5, 3000);
                ps.executeUpdate();

                ps.setInt(1, 1003);
                ps.setInt(2, 2);
                ps.setInt(3, 103);
                ps.setInt(4, 1);
                ps.setDouble(5, 800);
                ps.executeUpdate();

                ps.setInt(1, 1004);
                ps.setInt(2, 3);
                ps.setInt(3, 102);
                ps.setInt(4, 3);
                ps.setDouble(5, 4500);
                ps.executeUpdate();
            }

            System.out.println("Customer Purchase Details");
            String purchaseQuery = "SELECT c.customer_name, p.product_name, o.quantity, o.total_amount " +
                    "FROM customers c " +
                    "JOIN orders o ON c.customer_id = o.customer_id " +
                    "JOIN products p ON o.product_id = p.product_id " +
                    "ORDER BY c.customer_id, o.order_id";

            try (PreparedStatement ps = con.prepareStatement(purchaseQuery);
                 ResultSet rs = ps.executeQuery()) {
                System.out.printf("%-15s %-15s %-10s %-12s%n",
                        "Customer", "Product", "Quantity", "Total Amount");

                while (rs.next()) {
                    System.out.printf("%-15s %-15s %-10d %-12.2f%n",
                            rs.getString("customer_name"),
                            rs.getString("product_name"),
                            rs.getInt("quantity"),
                            rs.getDouble("total_amount"));
                }
            }

            System.out.println("\nAll Customers and Their Order Counts");
            String countQuery = "SELECT c.customer_name, COUNT(o.order_id) AS order_count " +
                    "FROM customers c " +
                    "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                    "GROUP BY c.customer_id, c.customer_name " +
                    "ORDER BY c.customer_id";

            try (PreparedStatement ps = con.prepareStatement(countQuery);
                 ResultSet rs = ps.executeQuery()) {
                System.out.printf("%-15s %-12s%n", "Customer", "Order Count");

                while (rs.next()) {
                    System.out.printf("%-15s %-12d%n",
                            rs.getString("customer_name"),
                            rs.getInt("order_count"));
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}