import java.sql.*;
import java.util.Scanner;

public class App10 {

    private static final String URL = "jdbc:mysql://localhost:3306/bank_db";
    private static final String USER = "root";
    private static final String PASSWORD = "123457689121@Abhi-";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner scanner = new Scanner(System.in)) {

            BankRepository repo = new BankRepository(conn);

            while (true) {
                System.out.println("\n--- Bank Account Management ---");
                System.out.println("1. Create Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account by ID");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Exit");
                System.out.print("Choice: ");

                int choice = readInt(scanner);
                switch (choice) {
                    case 1 -> repo.createAccount(scanner);
                    case 2 -> repo.displayAllAccounts();
                    case 3 -> repo.searchAccount(scanner);
                    case 4 -> repo.deposit(scanner);
                    case 5 -> repo.withdraw(scanner);
                    case 6 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database connection error: " + e.getMessage());
        }
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Enter a valid amount: ");
            scanner.next();
        }
        double val = scanner.nextDouble();
        scanner.nextLine();
        return val;
    }

    static class BankRepository {
        private final Connection conn;

        BankRepository(Connection conn) {
            this.conn = conn;
        }

        void createAccount(Scanner scanner) throws SQLException {
            System.out.print("Account ID: ");
            int id = readInt(scanner);
            System.out.print("Customer Name: ");
            String name = scanner.nextLine();
            System.out.print("Account Type: ");
            String type = scanner.nextLine();
            System.out.print("Initial Balance: ");
            double balance = readDouble(scanner);

            String sql = "INSERT INTO bank_accounts (account_id, customer_name, account_type, balance) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, type);
                ps.setDouble(4, balance);
                ps.executeUpdate();
                System.out.println("Account created.");
            }
        }

        void displayAllAccounts() throws SQLException {
            String sql = "SELECT * FROM bank_accounts";
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("\nID | Customer Name | Type | Balance");
                System.out.println("----------------------------------------");
                while (rs.next()) {
                    System.out.printf("%d | %s | %s | %.2f%n", rs.getInt("account_id"), rs.getString("customer_name"), rs.getString("account_type"), rs.getDouble("balance"));
                }
            }
        }

        void searchAccount(Scanner scanner) throws SQLException {
            System.out.print("Account ID to search: ");
            int id = readInt(scanner);

            String sql = "SELECT * FROM bank_accounts WHERE account_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        System.out.printf("ID: %d | Name: %s | Type: %s | Balance: %.2f%n", rs.getInt("account_id"), rs.getString("customer_name"), rs.getString("account_type"), rs.getDouble("balance"));
                    } else {
                        System.out.println("Account not found.");
                    }
                }
            }
        }

        void deposit(Scanner scanner) throws SQLException {
            System.out.print("Account ID: ");
            int id = readInt(scanner);
            System.out.print("Deposit Amount: ");
            double amount = readDouble(scanner);

            if (amount <= 0) {
                System.out.println("Amount must be greater than 0.");
                return;
            }

            String sql = "UPDATE bank_accounts SET balance = balance + ? WHERE account_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setDouble(1, amount);
                ps.setInt(2, id);
                if (ps.executeUpdate() > 0) {
                    printBalance(id);
                } else {
                    System.out.println("Account not found.");
                }
            }
        }

        void withdraw(Scanner scanner) throws SQLException {
            System.out.print("Account ID: ");
            int id = readInt(scanner);
            System.out.print("Withdrawal Amount: ");
            double amount = readDouble(scanner);

            if (amount <= 0) {
                System.out.println("Amount must be greater than 0.");
                return;
            }

            Double currentBalance = getBalance(id);
            if (currentBalance == null) {
                System.out.println("Account not found.");
                return;
            }
            if (amount > currentBalance) {
                System.out.printf("Insufficient balance. Available: %.2f%n", currentBalance);
                return;
            }

            String sql = "UPDATE bank_accounts SET balance = balance - ? WHERE account_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setDouble(1, amount);
                ps.setInt(2, id);
                ps.executeUpdate();
                printBalance(id);
            }
        }

        private Double getBalance(int id) throws SQLException {
            String sql = "SELECT balance FROM bank_accounts WHERE account_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getDouble("balance") : null;
                }
            }
        }

        private void printBalance(int id) throws SQLException {
            Double bal = getBalance(id);
            if (bal != null) {
                System.out.printf("Updated Balance: %.2f%n", bal);
            }
        }
    }
}