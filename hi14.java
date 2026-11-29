import java.sql.*;
import java.util.*;

class Product {
    private int productId;
    private String productName;
    private double price;
    private int stockQuantity;

    public Product(int productId, String productName, double price, int stockQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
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

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void display() {
        System.out.println(productId + " | " + productName + " | ₹" + price
                + " | Stock: " + stockQuantity);
    }
}

public class Main {
    static final String URL = "jdbc:mysql://localhost:3030/shopping";
    static final String USER = "root";
    static final String PASSWORD = "123457689121@Abhi-";

    public static void main(String[] args) {
        ArrayList<Product> productList = new ArrayList<>();
        HashMap<Integer, Double> priceMap = new HashMap<>();

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            // 1. Retrieve products and store them in ArrayList and HashMap
            String selectQuery = "SELECT * FROM products";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(selectQuery)) {

                while (rs.next()) {
                    Product product = new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getDouble("price"),
                            rs.getInt("stock_quantity")
                    );

                    productList.add(product);
                    priceMap.put(product.getProductId(), product.getPrice());
                }
            }

            // 2. Display all products using ArrayList
            System.out.println("----- All Products -----");
            for (Product product : productList) {
                product.display();
            }

            // 3. Search for a product price using HashMap
            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter product ID to search price: ");
            int searchId = sc.nextInt();

            if (priceMap.containsKey(searchId)) {
                System.out.println("Product price: ₹" + priceMap.get(searchId));
            } else {
                System.out.println("Product ID not found.");
            }

            // 4. Display products costing more than ₹5,000
            System.out.println("\n----- Products Above ₹5,000 -----");
            for (Product product : productList) {
                if (product.getPrice() > 5000) {
                    product.display();
                }
            }

            // 5. Update product price in MySQL and collections
            System.out.print("\nEnter product ID to update price: ");
            int updateId = sc.nextInt();

            System.out.print("Enter new price: ");
            double newPrice = sc.nextDouble();

            String updateQuery = "UPDATE products SET price = ? WHERE product_id = ?";

            try (PreparedStatement ps = con.prepareStatement(updateQuery)) {
                ps.setDouble(1, newPrice);
                ps.setInt(2, updateId);

                int rowsUpdated = ps.executeUpdate();

                if (rowsUpdated > 0) {
                    // Update the corresponding ArrayList object
                    for (Product product : productList) {
                        if (product.getProductId() == updateId) {
                            product.setPrice(newPrice);
                            break;
                        }
                    }

                    // Update the corresponding HashMap entry
                    priceMap.put(updateId, newPrice);

                    System.out.println("Product price updated successfully.");
                } else {
                    System.out.println("Product ID not found. No update performed.");
                }
            }

            // 6. Display final product list
            System.out.println("\n----- Final Product List -----");
            for (Product product : productList) {
                product.display();
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}