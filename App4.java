
import java.sql.*;
import java.util.Scanner;



class App4{
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3030/college";
        
        String username="root";

        String password="123457689121@Abhi-";
        Scanner sc = new Scanner(System.in);
        char ch;

        try{
            Connection con =DriverManager.getConnection(url,username,password);
            System.out.println("connection sucessfull");

            do { 
                System.out.println("emnter emp id:");
                int id = sc.nextInt();

                System.out.println("enter the emp name");
                String name=sc.next();

                System.out.println("enter the emp designation:");
                String  desg=sc.next();

                System.out.println("enter the salary");
                Double sal= sc.nextDouble();

                System.out.println("enter the department");
                String dept=sc.next();

                String query = "insert into employees values(?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1,id);

                ps.setString(2,name);

                ps.setString(3,desg);

                ps.setDouble(4,sal);

                ps.setString(5,dept);

                ps.executeUpdate();

                System.out.println("inserted");

                System.out.println("for more press :y/Y");
                ch=sc.next().charAt(0);




            } while (ch=='y' || ch=='Y');







        }

        catch(Exception e)
        {
            System.out.println("Errorrr!!!!!");
        }
                        

    }
}