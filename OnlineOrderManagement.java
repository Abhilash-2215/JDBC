import java.sql.*;
import java.util.*;

class Order {

    int orderId;
    String customerName;
    String productName;
    double totalAmount;
    String orderStatus;

    Order(int orderId, String customerName, String productName,
          double totalAmount, String orderStatus) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.productName = productName;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
    }

    void display() {
        System.out.println(
            orderId + "\t" + customerName + "\t"
            + productName + "\t" + totalAmount + "\t"
            + orderStatus
        );
    }
}

public class OnlineOrderManagement {

    static Scanner sc = new Scanner(System.in);

    static LinkedHashMap<Integer, Order> orders =
        new LinkedHashMap<>();

    static LinkedList<Order> pendingOrders =
        new LinkedList<>();

    static Connection con;

    public static void main(String[] args) throws Exception {

        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3030/shopping",
            "root",
            "your_password"
        );

        retrieveOrders();

        int choice;

        do {
            System.out.println("\n===== ONLINE ORDER MANAGEMENT =====");
            System.out.println("1. Display All Orders");
            System.out.println("2. Display Pending Orders");
            System.out.println("3. Process First Pending Order");
            System.out.println("4. Display Remaining Pending Orders");
            System.out.println("5. Insert New Order");
            System.out.println("6. Update Order Status");
            System.out.println("7. Delete Order");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayAllOrders();
                    break;

                case 2:
                    displayPendingOrders();
                    break;

                case 3:
                    processFirstPendingOrder();
                    break;

                case 4:
                    displayRemainingPendingOrders();
                    break;

                case 5:
                    insertOrder();
                    break;

                case 6:
                    updateOrderStatus();
                    break;

                case 7:
                    deleteOrder();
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

    static void retrieveOrders() throws SQLException {

        String query = "SELECT * FROM orders";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {

            Order o = new Order(
                rs.getInt("order_id"),
                rs.getString("customer_name"),
                rs.getString("product_name"),
                rs.getDouble("total_amount"),
                rs.getString("order_status")
            );

            orders.put(o.orderId, o);

            if (o.orderStatus.equalsIgnoreCase("Pending")) {
                pendingOrders.add(o);
            }
        }

        rs.close();
        st.close();

        System.out.println("Orders retrieved successfully!");
    }

    static void displayAllOrders() {

        System.out.println(
            "\nOrder ID\tCustomer\tProduct\tAmount\tStatus"
        );

        for (Order o : orders.values()) {
            o.display();
        }
    }

    static void displayPendingOrders() {

        System.out.println("\nPending Orders:");

        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders!");
            return;
        }

        for (Order o : pendingOrders) {
            o.display();
        }
    }

    static void processFirstPendingOrder() throws SQLException {

        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders to process!");
            return;
        }

        Order o = pendingOrders.getFirst();

        String query =
            "UPDATE orders SET order_status = ? WHERE order_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, "Processed");
        ps.setInt(2, o.orderId);

        int rows = ps.executeUpdate();

        if (rows > 0) {

            o.orderStatus = "Processed";

            pendingOrders.removeFirst();

            System.out.println("Order processed successfully!");
            System.out.println("Processed Order ID: " + o.orderId);

        } else {
            System.out.println("Order processing failed!");
        }

        ps.close();
    }

    static void displayRemainingPendingOrders() {

        System.out.println("\nRemaining Pending Orders:");

        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders remaining!");
            return;
        }

        for (Order o : pendingOrders) {
            o.display();
        }
    }

    static void insertOrder() throws SQLException {

        System.out.print("Enter order ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter customer name: ");
        String customer = sc.nextLine();

        System.out.print("Enter product name: ");
        String product = sc.nextLine();

        System.out.print("Enter total amount: ");
        double amount = sc.nextDouble();

        String status = "Pending";

        String query = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);
        ps.setString(2, customer);
        ps.setString(3, product);
        ps.setDouble(4, amount);
        ps.setString(5, status);

        int rows = ps.executeUpdate();

        if (rows > 0) {

            Order o = new Order(
                id, customer, product, amount, status
            );

            orders.put(id, o);
            pendingOrders.add(o);

            System.out.println("Order inserted successfully!");
        } else {
            System.out.println("Order insertion failed!");
        }

        ps.close();
    }

    static void updateOrderStatus() throws SQLException {

        System.out.print("Enter order ID: ");
        int id = sc.nextInt();

        Order o = orders.get(id);

        if (o == null) {
            System.out.println("Order not found!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter new status: ");
        String status = sc.nextLine();

        String query =
            "UPDATE orders SET order_status = ? WHERE order_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, status);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {

            o.orderStatus = status;

            if (status.equalsIgnoreCase("Pending")) {
                if (!pendingOrders.contains(o)) {
                    pendingOrders.add(o);
                }
            } else {
                pendingOrders.remove(o);
            }

            System.out.println("Order status updated successfully!");
        } else {
            System.out.println("Status update failed!");
        }

        ps.close();
    }

    static void deleteOrder() throws SQLException {

        System.out.print("Enter order ID to delete: ");
        int id = sc.nextInt();

        Order o = orders.get(id);

        if (o == null) {
            System.out.println("Order not found!");
            return;
        }

        String query = "DELETE FROM orders WHERE order_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {

            orders.remove(id);
            pendingOrders.remove(o);

            System.out.println("Order deleted successfully!");
        } else {
            System.out.println("Order deletion failed!");
        }

        ps.close();
    }
}