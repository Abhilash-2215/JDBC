import java.sql.*;
import java.util.Scanner;

public class App14{

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3030/college";
        String username = "root";
        String password = "123457689121@Abhi-";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            Statement st = con.createStatement();

            String createTable = "CREATE TABLE IF NOT EXISTS electricity_bills (" +
                    "bill_id INT PRIMARY KEY, " +
                    "customer_name VARCHAR(100), " +
                    "units_consumed INT, " +
                    "amount DOUBLE, " +
                    "payment_status VARCHAR(20))";

            st.executeUpdate(createTable);

            String insert = "INSERT IGNORE INTO electricity_bills VALUES " +
                    "(101, 'Abhi', 250, 1500, 'Unpaid')," +
                    "(102, 'Ravi', 150, 800, 'Paid')," +
                    "(103, 'Sita', 300, 2000, 'Unpaid')," +
                    "(104, 'Kiran', 180, 900, 'Paid')," +
                    "(105, 'Priya', 220, 1300, 'Unpaid')";

            st.executeUpdate(insert);

            int choice;

            do {
                System.out.println("\n1. Insert Electricity Bill");
                System.out.println("2. Display All Bills");
                System.out.println("3. Search Bill by ID");
                System.out.println("4. Display Unpaid Bills");
                System.out.println("5. Display Customers Consuming More Than 200 Units");
                System.out.println("6. Update Payment Status");
                System.out.println("7. Display Total Unpaid Amount");
                System.out.println("8. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Bill ID: ");
                        int billId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Units Consumed: ");
                        int units = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();

                        sc.nextLine();

                        System.out.print("Enter Payment Status: ");
                        String status = sc.nextLine();

                        String insertQuery = "INSERT INTO electricity_bills VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(insertQuery);

                        ps.setInt(1, billId);
                        ps.setString(2, name);
                        ps.setInt(3, units);
                        ps.setDouble(4, amount);
                        ps.setString(5, status);

                        ps.executeUpdate();

                        System.out.println("Bill inserted successfully.");
                        ps.close();
                        break;

                    case 2:
                        displayBills(con);
                        break;

                    case 3:
                        System.out.print("Enter Bill ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery = "SELECT * FROM electricity_bills WHERE bill_id = ?";

                        PreparedStatement ps2 = con.prepareStatement(searchQuery);
                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Bill ID: " + rs2.getInt("bill_id"));
                            System.out.println("Customer Name: " + rs2.getString("customer_name"));
                            System.out.println("Units Consumed: " + rs2.getInt("units_consumed"));
                            System.out.println("Amount: " + rs2.getDouble("amount"));
                            System.out.println("Payment Status: " + rs2.getString("payment_status"));
                        } else {
                            System.out.println("Bill not found.");
                        }

                        rs2.close();
                        ps2.close();
                        break;

                    case 4:
                        String unpaidQuery = "SELECT * FROM electricity_bills WHERE payment_status = 'Unpaid'";

                        ResultSet rs3 = st.executeQuery(unpaidQuery);

                        System.out.println("\nUnpaid Bills:");

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("bill_id") + "\t" +
                                rs3.getString("customer_name") + "\t" +
                                rs3.getInt("units_consumed") + "\t" +
                                rs3.getDouble("amount") + "\t" +
                                rs3.getString("payment_status")
                            );
                        }

                        rs3.close();
                        break;

                    case 5:
                        String unitsQuery = "SELECT * FROM electricity_bills WHERE units_consumed > 200";

                        ResultSet rs4 = st.executeQuery(unitsQuery);

                        System.out.println("\nCustomers Consuming More Than 200 Units:");

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("bill_id") + "\t" +
                                rs4.getString("customer_name") + "\t" +
                                rs4.getInt("units_consumed")
                            );
                        }

                        rs4.close();
                        break;

                    case 6:
                        System.out.print("Enter Bill ID: ");
                        int updateId = sc.nextInt();

                        String updateQuery = "UPDATE electricity_bills SET payment_status = 'Paid' WHERE bill_id = ?";

                        PreparedStatement ps3 = con.prepareStatement(updateQuery);
                        ps3.setInt(1, updateId);

                        int rows = ps3.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Payment status updated successfully.");
                        } else {
                            System.out.println("Bill ID not found.");
                        }

                        ps3.close();
                        break;

                    case 7:
                        String totalQuery = "SELECT SUM(amount) AS total FROM electricity_bills WHERE payment_status = 'Unpaid'";

                        ResultSet rs5 = st.executeQuery(totalQuery);

                        if (rs5.next()) {
                            System.out.println("Total Unpaid Amount: " + rs5.getDouble("total"));
                        }

                        rs5.close();
                        break;

                    case 8:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 8);

            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }

    static void displayBills(Connection con) throws SQLException {

        String query = "SELECT * FROM electricity_bills";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\nBill ID\tCustomer\tUnits\tAmount\tStatus");

        while (rs.next()) {
            System.out.println(
                rs.getInt("bill_id") + "\t" +
                rs.getString("customer_name") + "\t" +
                rs.getInt("units_consumed") + "\t" +
                rs.getDouble("amount") + "\t" +
                rs.getString("payment_status")
            );
        }

        rs.close();
        st.close();
    }
}