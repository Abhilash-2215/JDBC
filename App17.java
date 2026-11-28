import java.sql.*;
import java.util.Scanner;

public class App17 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3030/college";
        String username = "root";
        String password = "123457689121@Abhi-";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);
            Statement st = con.createStatement();

            String createTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "user_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "username VARCHAR(50) UNIQUE, " +
                    "password VARCHAR(255), " +
                    "email VARCHAR(100))";

            st.executeUpdate(createTable);

            int choice;

            do {
                System.out.println("\n1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Username: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Password: ");
                        String pass = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        String insertQuery = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
                        PreparedStatement ps = con.prepareStatement(insertQuery);

                        ps.setString(1, name);
                        ps.setString(2, pass);
                        ps.setString(3, email);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Registration successful.");
                        }

                        ps.close();
                        break;

                    case 2:
                        System.out.print("Enter Username: ");
                        String loginName = sc.nextLine();

                        System.out.print("Enter Password: ");
                        String loginPass = sc.nextLine();

                        String loginQuery = "SELECT * FROM users WHERE username = ? AND password = ?";
                        PreparedStatement ps2 = con.prepareStatement(loginQuery);

                        ps2.setString(1, loginName);
                        ps2.setString(2, loginPass);

                        ResultSet rs = ps2.executeQuery();

                        if (rs.next()) {
                            System.out.println("Login successful. Welcome, " + loginName + "!");
                        } else {
                            System.out.println("Invalid username or password.");
                        }

                        rs.close();
                        ps2.close();
                        break;

                    case 3:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 3);

            st.close();
            con.close();

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Username already exists.");
        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}