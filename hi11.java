import java.sql.*;
import java.util.HashSet;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3030/shopping",
            "root",
            "123457689121@Abhi"
        );
    }
}

class ProductDAO {
    HashSet<String> getAllCategories() throws Exception {
        HashSet<String> categories = new HashSet<>();

        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM products";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            categories.add(rs.getString("category"));
        }

        con.close();
        return categories;
    }

    void insertProduct(int id, String name, String category, double price)
            throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO products VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, category);
        ps.setDouble(4, price);

        ps.executeUpdate();
        con.close();

        System.out.println("Product inserted successfully.");
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        HashSet<String> categories = dao.getAllCategories();

        while (true) {
            System.out.println("\n1. Display Unique Categories");
            System.out.println("2. Search Category");
            System.out.println("3. Add Category");
            System.out.println("4. Remove Category");
            System.out.println("5. Display Total Categories");
            System.out.println("6. Add Product to Database");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                for (String category : categories) {
                    System.out.println(category);
                }

            } else if (choice == 2) {
                System.out.print("Enter category to search: ");
                String category = sc.nextLine();

                if (categories.contains(category)) {
                    System.out.println("Category exists.");
                } else {
                    System.out.println("Category not found.");
                }

            } else if (choice == 3) {
                System.out.print("Enter new category: ");
                String category = sc.nextLine();

                categories.add(category);
                System.out.println("Category added to HashSet.");

            } else if (choice == 4) {
                System.out.print("Enter category to remove: ");
                String category = sc.nextLine();

                if (categories.remove(category)) {
                    System.out.println("Category removed.");
                } else {
                    System.out.println("Category not found.");
                }

            } else if (choice == 5) {
                System.out.println("Total unique categories: " + categories.size());

            } else if (choice == 6) {
                System.out.print("Product ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Product Name: ");
                String name = sc.nextLine();

                System.out.print("Category: ");
                String category = sc.nextLine();

                System.out.print("Price: ");
                double price = sc.nextDouble();
                sc.nextLine();

                dao.insertProduct(id, name, category, price);
                categories.add(category);

            } else if (choice == 7) {
                break;
            }
        }

        sc.close();
    }
}