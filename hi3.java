import java.sql.*;
import java.util.Scanner;

abstract class LibraryMember {
    private int memberId;
    private String memberName;

    LibraryMember(int id, String name) {
        memberId = id;
        memberName = name;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    abstract int calculateBorrowLimit();

    abstract String getMemberType();
}

class StudentMember extends LibraryMember {
    StudentMember(int id, String name) {
        super(id, name);
    }

    int calculateBorrowLimit() {
        return 3;
    }

    String getMemberType() {
        return "Student";
    }
}

class FacultyMember extends LibraryMember {
    FacultyMember(int id, String name) {
        super(id, name);
    }

    int calculateBorrowLimit() {
        return 5;
    }

    String getMemberType() {
        return "Faculty";
    }
}

class Book {
    private int bookId;
    private String bookName;
    private String author;
    private int availableCopies;

    Book(int id, String name, String author, int copies) {
        bookId = id;
        bookName = name;
        this.author = author;
        availableCopies = copies;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }
}

class DBConnection {
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3030/library",
                "root",
                "123457689121@Abhi-"
        );
    }
}

class LibraryDAO {

    void addBook(Book b) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO books VALUES (?, ?, ?, ?)"
        );

        ps.setInt(1, b.getBookId());
        ps.setString(2, b.getBookName());
        ps.setString(3, b.getAuthor());
        ps.setInt(4, b.getAvailableCopies());

        ps.executeUpdate();

        System.out.println("Book added successfully");

        ps.close();
        con.close();
    }

    void displayBooks() throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM books"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                    rs.getInt("bookId") + " " +
                    rs.getString("bookName") + " " +
                    rs.getString("author") + " " +
                    rs.getInt("availableCopies")
            );
        }

        rs.close();
        ps.close();
        con.close();
    }

    void searchBook(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM books WHERE bookId = ?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Book Name: " +
                    rs.getString("bookName"));

            System.out.println("Author: " +
                    rs.getString("author"));

            System.out.println("Available Copies: " +
                    rs.getInt("availableCopies"));
        } else {
            System.out.println("Book not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    void registerMember(LibraryMember m) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO members VALUES (?, ?, ?)"
        );

        ps.setInt(1, m.getMemberId());
        ps.setString(2, m.getMemberName());
        ps.setString(3, m.getMemberType());

        ps.executeUpdate();

        System.out.println("Member registered successfully");
        System.out.println("Borrow Limit: " +
                m.calculateBorrowLimit());

        ps.close();
        con.close();
    }

    void issueBook(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "UPDATE books SET availableCopies = availableCopies - 1 " +
                "WHERE bookId = ? AND availableCopies > 0"
        );

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Book issued successfully");
        } else {
            System.out.println("Book not available");
        }

        ps.close();
        con.close();
    }

    void returnBook(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "UPDATE books SET availableCopies = availableCopies + 1 " +
                "WHERE bookId = ?"
        );

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Book returned successfully");
        } else {
            System.out.println("Book not found");
        }

        ps.close();
        con.close();
    }

    void availableBooks() throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM books WHERE availableCopies > 0"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                    rs.getInt("bookId") + " " +
                    rs.getString("bookName") + " " +
                    rs.getInt("availableCopies")
            );
        }

        rs.close();
        ps.close();
        con.close();
    }
}

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();

        System.out.println("1. Add Book");
        System.out.println("2. Display Books");
        System.out.println("3. Search Book");
        System.out.println("4. Register Student");
        System.out.println("5. Register Faculty");
        System.out.println("6. Issue Book");
        System.out.println("7. Return Book");
        System.out.println("8. Available Books");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Book Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            System.out.print("Enter Copies: ");
            int copies = sc.nextInt();

            Book b = new Book(id, name, author, copies);
            dao.addBook(b);

        } else if (choice == 2) {
            dao.displayBooks();

        } else if (choice == 3) {
            System.out.print("Enter Book ID: ");
            dao.searchBook(sc.nextInt());

        } else if (choice == 4 || choice == 5) {
            System.out.print("Enter Member ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Member Name: ");
            String name = sc.nextLine();

            LibraryMember m;

            if (choice == 4) {
                m = new StudentMember(id, name);
            } else {
                m = new FacultyMember(id, name);
            }

            dao.registerMember(m);

        } else if (choice == 6) {
            System.out.print("Enter Book ID: ");
            dao.issueBook(sc.nextInt());

        } else if (choice == 7) {
            System.out.print("Enter Book ID: ");
            dao.returnBook(sc.nextInt());

        } else if (choice == 8) {
            dao.availableBooks();

        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}