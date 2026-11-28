import java.sql.*;
import java.util.Scanner;

public class App18 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3030/college";
        String username = "root";
        String password = "123457689121@Abhi-";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);
            Statement st = con.createStatement();

            String createTable = "CREATE TABLE IF NOT EXISTS customers (" +
                    "customer_id INT PRIMARY KEY, " +
                    "customer_name VARCHAR(100), " +
                    "email VARCHAR(100), " +
                    "phone VARCHAR(15))";

            st.executeUpdate(createTable);

            String insert = "INSERT IGNORE INTO customers VALUES " +
                    "(101, 'Abhi', 'abhi@gmail.com', '9876543210')," +
                    "(102, 'Ravi', 'ravi@gmail.com', '9876543211')," +
                    "(103, 'Sita', 'sita@gmail.com', '9876543212')," +
                    "(104, 'Kiran', 'kiran@gmail.com', '9876543213')," +
                    "(105, 'Priya', 'priya@gmail.com', '9876543214')," +
                    "(106, 'Rahul', 'rahul@gmail.com', '9876543215')," +
                    "(107, 'Anu', 'anu@gmail.com', '9876543216')," +
                    "(108, 'Vijay', 'vijay@gmail.com', '9876543217')," +
                    "(109, 'Meena', 'meena@gmail.com', '9876543218')," +
                    "(110, 'Arjun', 'arjun@gmail.com', '9876543219')";

            st.executeUpdate(insert);

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            String searchQuery = "SELECT * FROM customers WHERE customer_id = ?";
            PreparedStatement ps = con.prepareStatement(searchQuery);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nCustomer Name: " + rs.getString("customer_name"));
                System.out.println("Existing Email: " + rs.getString("email"));
                System.out.println("Existing Phone: " + rs.getString("phone"));

                System.out.print("\nEnter New Email: ");
                String email = sc.nextLine();

                System.out.print("Enter New Phone Number: ");
                String phone = sc.nextLine();

                String updateQuery = "UPDATE customers SET email = ?, phone = ? WHERE customer_id = ?";
                PreparedStatement ps2 = con.prepareStatement(updateQuery);

                ps2.setString(1, email);
                ps2.setString(2, phone);
                ps2.setInt(3, id);

                int rows = ps2.executeUpdate();

                if (rows > 0) {
                    System.out.println("\nCustomer details updated successfully.");
                }

                ps2.close();

                String updatedQuery = "SELECT * FROM customers WHERE customer_id = ?";
                PreparedStatement ps3 = con.prepareStatement(updatedQuery);
                ps3.setInt(1, id);

                ResultSet rs2 = ps3.executeQuery();

                if (rs2.next()) {
                    System.out.println("\nUpdated Customer Details:");
                    System.out.println("Customer ID: " + rs2.getInt("customer_id"));
                    System.out.println("Customer Name: " + rs2.getString("customer_name"));
                    System.out.println("Email: " + rs2.getString("email"));
                    System.out.println("Phone: " + rs2.getString("phone"));
                }

                rs2.close();
                ps3.close();

            } else {
                System.out.println("Customer ID not found.");
            }

            rs.close();
            ps.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}