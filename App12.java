import java.sql.*;
import java.util.Scanner;

public class App12 {

    static final String URL = "jdbc:mysql://localhost:3030/college";
    static final String USER = "root";
    static final String PASSWORD = "123457689121@Abhi-";

    static void printOrder(ResultSet rs) throws SQLException {
        System.out.println("Order ID: " + rs.getInt("order_id"));
        System.out.println("Customer Name: " + rs.getString("customer_name"));
        System.out.println("Product Name: " + rs.getString("product_name"));
        System.out.println("Quantity: " + rs.getInt("quantity"));
        System.out.println("Total Amount: " + rs.getDouble("total_amount"));
        System.out.println("Order Status: " + rs.getString("order_status"));
        
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in); Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
           
            while (true) {
                System.out.println(" Online Order Management ");
                System.out.println("1. Insert Order");
                System.out.println("2. Display All Orders");
                System.out.println("3. Search Order by ID");
                System.out.println("4. Display Orders by Customer");
                System.out.println("5. Update Order Status");
                System.out.println("6. Display Pending Orders");
                System.out.println("7. Delete Cancelled Order");
                System.out.println("8. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1: {
                        System.out.print("Order ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Customer Name: ");
                        String cname = sc.nextLine();
                        System.out.print("Product Name: ");
                        String pname = sc.nextLine();
                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();
                        System.out.print("Total Amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Order Status: ");
                        String status = sc.nextLine();
                        String sql = "INSERT INTO orders VALUES (?, ?, ?, ?, ?, ?)";
                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setInt(1, id);
                            ps.setString(2, cname);
                            ps.setString(3, pname);
                            ps.setInt(4, qty);
                            ps.setDouble(5, amount);
                            ps.setString(6, status);
                            int rows = ps.executeUpdate();
                        
                        }
                        break;
                    }
                    case 2: {
                        String sql = "SELECT * FROM orders";
                        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
                            boolean found = false;
                            while (rs.next()) {
                                printOrder(rs);
                                found = true;
                            }
                            if (!found) System.out.println("No Orders Found");
                        }
                        break;
                    }
                    case 3: {
                        System.out.print("Enter Order ID: ");
                        int oid = sc.nextInt();
                        String sql = "SELECT * FROM orders WHERE order_id = ?";
                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setInt(1, oid);
                            try (ResultSet rs = ps.executeQuery()) {
                                if (rs.next()) {
                                    printOrder(rs);
                                } else {
                                    System.out.println("Order Not Found");
                                }
                            }
                        }
                        break;
                    }
                    case 4: {
                        System.out.print("Enter Customer Name: ");
                        String customer = sc.nextLine();
                        String sql = "SELECT * FROM orders WHERE customer_name = ?";
                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setString(1, customer);
                            try (ResultSet rs = ps.executeQuery()) {
                                boolean found = false;
                                while (rs.next()) {
                                    printOrder(rs);
                                    found = true;
                                }
                                if (!found) System.out.println("No Orders for this Customer");
                            }
                        }
                        break;
                    }
                    case 5: {
                        System.out.print("Enter Order ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Status: ");
                        String newStatus = sc.nextLine();
                        String sql = "UPDATE orders SET order_status = ? WHERE order_id = ?";
                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setString(1, newStatus);
                            ps.setInt(2, updateId);
                            int rows = ps.executeUpdate();
                            System.out.println(rows > 0 ? "Status Updated" : "Order Not Found");
                        }
                        break;
                    }
                    case 6: {
                        String sql = "SELECT * FROM orders WHERE LOWER(TRIM(order_status)) = 'pending'";
                        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
                            boolean found = false;
                            while (rs.next()) {
                                printOrder(rs);
                                found = true;
                            }
                            if (!found) System.out.println("No Pending Orders");
                        }
                        break;
                    }
                    case 7: {
                        System.out.print("Enter Cancelled Order ID: ");
                        int deleteId = sc.nextInt();
                        String sql = "DELETE FROM orders WHERE order_id = ? AND LOWER(TRIM(order_status)) = 'cancelled'";
                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setInt(1, deleteId);
                            int rows = ps.executeUpdate();
                            System.out.println(rows > 0 ? "Cancelled Order Deleted" : "Order Not Found or Not Cancelled");
                        }
                        break;
                    }
                    case 8:
                        System.out.println("Thank You");
                        return;
                    default:
                        System.out.println("Invalid Choice");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}