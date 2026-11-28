import java.sql.*;
import java.util.Scanner;

public class App19 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3030/college";
        String username = "root";
        String password = "123457689121@Abhi-";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);
            Statement st = con.createStatement();

            String createTable = "CREATE TABLE IF NOT EXISTS sales (" +
                    "sale_id INT PRIMARY KEY, " +
                    "product_name VARCHAR(100), " +
                    "quantity INT, " +
                    "amount DOUBLE, " +
                    "sale_date DATE)";

            st.executeUpdate(createTable);

            String insert = "INSERT IGNORE INTO sales VALUES " +
                    "(1, 'Laptop', 2, 100000, '2026-11-01')," +
                    "(2, 'Mobile', 3, 45000, '2026-11-01')," +
                    "(3, 'Keyboard', 5, 6000, '2026-11-02')," +
                    "(4, 'Mouse', 10, 5000, '2026-11-02')," +
                    "(5, 'Monitor', 2, 24000, '2026-11-03')," +
                    "(6, 'Headphones', 4, 8000, '2026-11-03')," +
                    "(7, 'Tablet', 2, 50000, '2026-11-04')," +
                    "(8, 'Printer', 1, 8000, '2026-11-04')," +
                    "(9, 'Smartwatch', 3, 15000, '2026-11-05')," +
                    "(10, 'Speaker', 2, 6000, '2026-11-05')," +
                    "(11, 'Laptop', 1, 50000, '2026-11-06')," +
                    "(12, 'Mobile', 2, 30000, '2026-11-06')," +
                    "(13, 'Monitor', 3, 36000, '2026-11-07')," +
                    "(14, 'Keyboard', 4, 4800, '2026-11-07')," +
                    "(15, 'Headphones', 5, 10000, '2026-11-08')";

            st.executeUpdate(insert);

            String allSales = "SELECT * FROM sales";
            ResultSet rs = st.executeQuery(allSales);

            System.out.println("\nAll Sales Records:");
            System.out.println("ID\tProduct\t\tQuantity\tAmount\t\tDate");

            while (rs.next()) {
                System.out.println(rs.getInt("sale_id") + "\t" +
                        rs.getString("product_name") + "\t\t" +
                        rs.getInt("quantity") + "\t\t" +
                        rs.getDouble("amount") + "\t" +
                        rs.getDate("sale_date"));
            }

            rs.close();

            String reportQuery = "SELECT SUM(amount) AS total_revenue, " +
                    "AVG(amount) AS average_sales, " +
                    "MAX(amount) AS highest_sales, " +
                    "MIN(amount) AS lowest_sales, " +
                    "COUNT(*) AS total_transactions FROM sales";

            ResultSet rs2 = st.executeQuery(reportQuery);

            if (rs2.next()) {
                System.out.println("\nSales Report:");
                System.out.println("Total Revenue: " + rs2.getDouble("total_revenue"));
                System.out.println("Average Sales Amount: " + rs2.getDouble("average_sales"));
                System.out.println("Highest Sales Amount: " + rs2.getDouble("highest_sales"));
                System.out.println("Lowest Sales Amount: " + rs2.getDouble("lowest_sales"));
                System.out.println("Total Transactions: " + rs2.getInt("total_transactions"));
            }

            rs2.close();

            sc.nextLine();
            System.out.print("\nEnter Date to Search (YYYY-MM-DD): ");
            String date = sc.nextLine();

            String dateQuery = "SELECT * FROM sales WHERE sale_date = ?";
            PreparedStatement ps = con.prepareStatement(dateQuery);
            ps.setDate(1, Date.valueOf(date));

            ResultSet rs3 = ps.executeQuery();

            System.out.println("\nSales Records for " + date + ":");
            System.out.println("ID\tProduct\t\tQuantity\tAmount");

            boolean found = false;

            while (rs3.next()) {
                found = true;

                System.out.println(rs3.getInt("sale_id") + "\t" +
                        rs3.getString("product_name") + "\t\t" +
                        rs3.getInt("quantity") + "\t\t" +
                        rs3.getDouble("amount"));
            }

            if (!found) {
                System.out.println("No sales found for this date.");
            }

            rs3.close();
            ps.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}