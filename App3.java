
import java.sql.*;
import java.util.Scanner;



class App3{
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
                System.out.println("emnter student id:");
                int id = sc.nextInt();

                System.out.println("enter the student name");
                String name=sc.next();

                System.out.println("enter the student age");
                int age=sc.nextInt();

                System.out.println("enter the department");
                String dept=sc.next();

                System.out.println("enter the email");
                String email=sc.next();

                String query = "insert into students2 values(?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1,id);

                ps.setString(2,name);

                ps.setInt(3,age);

                ps.setString(4,dept);

                ps.setString(5,email);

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