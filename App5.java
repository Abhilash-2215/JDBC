
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.*;


public class App5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch;

        String url="jdbc:mysql://localhost:3030/college";

        String username="root";

        String password="123457689121@Abhi-";

        try{
            Connection con = DriverManager.getConnection(url,username,password);

            System.out.println("conn sucess");

            do { 
                System.out.println("enter produtid: ");
                int id=sc.nextInt();

                System.out.println("enter priod name");
                String name=sc.next();

                System.out.println("enter vatergory");

                String cat= sc.next();

                System.out.println("enter the price");
                Double price=sc.nextDouble();

                System.out.println("enter the quantity");

                int stock=sc.nextInt();


                String query="insert into products values(?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(query);

                 ps.setInt(1,id);

                ps.setString(2,name);

                ps.setString(3,cat);

                ps.setDouble(4,price);

                ps.setInt(5,stock);

                ps.executeUpdate();

                System.out.println("injected");

                

                System.out.println("want more press:y/Y");



                ch=sc.next().charAt(0);

                String query1="select * from products";

                PreparedStatement ps1 = con.prepareStatement(query1);

                ps1.executeQuery();

                System.out.println("enter id to search:");
                
                String query2="select * from products where id >=1";


                PreparedStatement ps2 = con.prepareStatement(query1);

                

                ps1.executeQuery();





            } while (ch=='y' || ch=='Y');
        }
        catch (Exception e)
        {
            System.out.println("errorrrrr!!!!!!!!!");
        }
    }    
}
