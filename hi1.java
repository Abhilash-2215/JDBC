import java.sql.*;
import java.util.Scanner;

abstract class BankAccount {
    private int accountId;
    private String customerName;
    private double balance;

    BankAccount(int id, String name, double balance) {
        this.accountId = id;
        this.customerName = name;
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    abstract double calculateInterest();

    abstract String getAccountType();
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int id, String name, double balance) {
        super(id, name, balance);
    }

    @Override
    double calculateInterest() {
        return getBalance() * 0.04;
    }

    @Override
    String getAccountType() {
        return "Savings";
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int id, String name, double balance) {
        super(id, name, balance);
    }

    @Override
    double calculateInterest() {
        return getBalance() * 0.02;
    }

    @Override
    String getAccountType() {
        return "Current";
    }
}

class DBConnection {
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3030/bank",
                "root",
                "your_password"
        );
    }
}

class BankAccountDAO {

    void insertAccount(BankAccount a) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)"
        );

        ps.setInt(1, a.getAccountId());
        ps.setString(2, a.getCustomerName());
        ps.setString(3, a.getAccountType());
        ps.setDouble(4, a.getBalance());

        ps.executeUpdate();

        System.out.println("Account created successfully");

        ps.close();
        con.close();
    }

    void displayAccount(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM bank_accounts WHERE accountId = ?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Account ID: " + rs.getInt("accountId"));
            System.out.println("Customer: " + rs.getString("customerName"));
            System.out.println("Account Type: " + rs.getString("accountType"));
            System.out.println("Balance: " + rs.getDouble("balance"));
        } else {
            System.out.println("Account not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    void updateBalance(int id, double amount) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "UPDATE bank_accounts SET balance = balance + ? WHERE accountId = ?"
        );

        ps.setDouble(1, amount);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Transaction successful");
            displayAccount(id);
        } else {
            System.out.println("Account not found");
        }

        ps.close();
        con.close();
    }

    void deposit(int id, double amount) throws SQLException {
        updateBalance(id, amount);
    }

    void withdraw(int id, double amount) throws SQLException {
        updateBalance(id, -amount);
    }
}

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        BankAccountDAO dao = new BankAccountDAO();

        System.out.println("1. Create Savings Account");
        System.out.println("2. Create Current Account");
        System.out.println("3. Display Account");
        System.out.println("4. Deposit");
        System.out.println("5. Withdraw");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1 || choice == 2) {
            System.out.print("Enter Account ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            BankAccount account;

            if (choice == 1) {
                account = new SavingsAccount(id, name, balance);
            } else {
                account = new CurrentAccount(id, name, balance);
            }

            dao.insertAccount(account);

            System.out.println("Interest: " + account.calculateInterest());

        } else if (choice == 3) {
            System.out.print("Enter Account ID: ");
            dao.displayAccount(sc.nextInt());

        } else if (choice == 4) {
            System.out.print("Enter Account ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Deposit Amount: ");
            double amount = sc.nextDouble();

            dao.deposit(id, amount);

        } else if (choice == 5) {
            System.out.print("Enter Account ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Withdrawal Amount: ");
            double amount = sc.nextDouble();

            dao.withdraw(id, amount);
        }

        sc.close();
    }
}