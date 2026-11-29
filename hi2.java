import java.sql.*;
import java.util.Scanner;

class Product {
    private int productId;
    private String productName;
    private String category;
    private double price;
    private int stockQuantity;

    Product(int id, String name, String category,
            double price, int stockQuantity) {
        this.productId = id;
        this.productName = name;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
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

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}

interface ProductOperations {
    void addProduct(Product p) throws SQLException;
    void viewProducts() throws SQLException;
    void searchProduct(int id) throws SQLException;
    void updateProduct(Product p) throws SQLException;
    void deleteProduct(int id) throws SQLException;
}

class DBConnection {
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3030/inventory",
                "root",
                "123457689121@Abhi-"
        );
    }
}

class ProductDAO implements ProductOperations {

    public void addProduct(Product p) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO products VALUES (?, ?, ?, ?, ?)"
        );

        ps.setInt(1, p.getProductId());
        ps.setString(2, p.getProductName());
        ps.setString(3, p.getCategory());
        ps.setDouble(4, p.getPrice());
        ps.setInt(5, p.getStockQuantity());

        ps.executeUpdate();

        System.out.println("Product added successfully");

        ps.close();
        con.close();
    }

    public void viewProducts() throws SQLException {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("productId") + " " +
                    rs.getString("productName") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("stockQuantity")
            );
        }

        rs.close();
        st.close();
        con.close();
    }

    public void searchProduct(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM products WHERE productId = ?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Product Name: " +
                    rs.getString("productName"));
            System.out.println("Price: " +
                    rs.getDouble("price"));
            System.out.println("Stock: " +
                    rs.getInt("stockQuantity"));
        } else {
            System.out.println("Product not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void updateProduct(Product p) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "UPDATE products SET price = ?, stockQuantity = ? WHERE productId = ?"
        );

        ps.setDouble(1, p.getPrice());
        ps.setInt(2, p.getStockQuantity());
        ps.setInt(3, p.getProductId());

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Product updated successfully");
        } else {
            System.out.println("Product not found");
        }

        ps.close();
        con.close();
    }

    public void deleteProduct(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM products WHERE productId = ?"
        );

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Product deleted successfully");
        } else {
            System.out.println("Product not found");
        }

        ps.close();
        con.close();
    }

    public void lowStock() throws SQLException {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
                "SELECT * FROM products WHERE stockQuantity < 10"
        );

        System.out.println("Low Stock Products:");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("productId") + " " +
                    rs.getString("productName") + " " +
                    rs.getInt("stockQuantity")
            );
        }

        rs.close();
        st.close();
        con.close();
    }
}

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Search Product");
        System.out.println("4. Update Product");
        System.out.println("5. Delete Product");
        System.out.println("6. Low Stock Products");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Stock Quantity: ");
            int stock = sc.nextInt();

            Product p = new Product(id, name, category, price, stock);
            dao.addProduct(p);

        } else if (choice == 2) {
            dao.viewProducts();

        } else if (choice == 3) {
            System.out.print("Enter Product ID: ");
            dao.searchProduct(sc.nextInt());

        } else if (choice == 4) {
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter New Stock: ");
            int stock = sc.nextInt();

            Product p = new Product(id, "", "", price, stock);
            dao.updateProduct(p);

        } else if (choice == 5) {
            System.out.print("Enter Product ID: ");
            dao.deleteProduct(sc.nextInt());

        } else if (choice == 6) {
            dao.lowStock();

        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}