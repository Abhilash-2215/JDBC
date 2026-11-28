import java.sql.*;
import java.util.Scanner;

public class App7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3030/college";
        String username = "root";
        String password = "123457689121@Abhi-";

        try {

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("connection success");

            int choice;

            do {

                System.out.println("\n1.Insert customer");
                System.out.println("2.Display All customers");
                System.out.println("3.Search customer By Id");
                System.out.println("4.Display Products By Category");
                System.out.println("5.Low Stock Products");
                System.out.println("6.Total Products");
                System.out.println("7.Exit");

                System.out.print("Enter choice : ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.println("enter product id");
                        int id = sc.nextInt();

                        System.out.println("enter product name");
                        String name = sc.next();

                        System.out.println("enter category");
                        String cat = sc.next();

                        System.out.println("enter price");
                        double price = sc.nextDouble();

                        System.out.println("enter quantity");
                        int stock = sc.nextInt();

                        String insert = "insert into products values(?,?,?,?,?)";

                        PreparedStatement ps = con.prepareStatement(insert);

                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setString(3, cat);
                        ps.setDouble(4, price);
                        ps.setInt(5, stock);

                        ps.executeUpdate();

                        System.out.println("product inserted");

                        break;

                    case 2:

                        String display = "select * from products";

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(display);

                        while (rs1.next()) {

                            System.out.println(
                                    rs1.getInt(1) + " " +
                                    rs1.getString(2) + " " +
                                    rs1.getString(3) + " " +
                                    rs1.getDouble(4) + " " +
                                    rs1.getInt(5));
                        }

                        break;

                    case 3:

                        System.out.println("enter product id");
                        int pid = sc.nextInt();

                        String search = "select * from products where id=?";

                        PreparedStatement ps2 = con.prepareStatement(search);

                        ps2.setInt(1, pid);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {

                            System.out.println(
                                    rs2.getInt(1) + " " +
                                    rs2.getString(2) + " " +
                                    rs2.getString(3) + " " +
                                    rs2.getDouble(4) + " " +
                                    rs2.getInt(5));
                        } else {
                            System.out.println("product not found");
                        }

                        break;

                    case 4:

                        System.out.println("enter category");
                        String category = sc.next();

                        String catQuery = "select * from products where category=?";

                        PreparedStatement ps3 = con.prepareStatement(catQuery);

                        ps3.setString(1, category);

                        ResultSet rs3 = ps3.executeQuery();

                        while (rs3.next()) {

                            System.out.println(
                                    rs3.getInt(1) + " " +
                                    rs3.getString(2) + " " +
                                    rs3.getString(3) + " " +
                                    rs3.getDouble(4) + " " +
                                    rs3.getInt(5));
                        }

                        break;

                    case 5:

                        String lowStock = "select * from products where stock < 10";

                        Statement st2 = con.createStatement();

                        ResultSet rs4 = st2.executeQuery(lowStock);

                        while (rs4.next()) {

                            System.out.println(
                                    rs4.getInt(1) + " " +
                                    rs4.getString(2) + " " +
                                    rs4.getString(3) + " " +
                                    rs4.getDouble(4) + " " +
                                    rs4.getInt(5));
                        }

                        break;

                    case 6:

                        String total = "select count(*) from products";

                        Statement st3 = con.createStatement();

                        ResultSet rs5 = st3.executeQuery(total);

                        if (rs5.next()) {
                            System.out.println("Total Products = " + rs5.getInt(1));
                        }

                        break;

                    case 7:

                        System.out.println("program ended");
                        break;

                    default:

                        System.out.println("wrong choice");
                }

            } while (choice != 7);

            con.close();

        } catch (Exception e) {

            System.out.println("errorrrrr!!!!!!!!!");
            System.out.println(e);
        }
    }
}