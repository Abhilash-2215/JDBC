import java.sql.*;
import java.util.Scanner;

public class Day11
{
    public static void main(String[] args)
    {
        String url="jdbc:mysql://localhost:3030/college";
        String username="root";
        String password="123457689121@Abhi-";

        Scanner sc=new Scanner(System.in);

        try
        {
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("connection sucessfull");

            while(true)
            {
                System.out.println("1.Add Book");
                System.out.println("2.Display All Books");
                System.out.println("3.Search Book By Id");
                System.out.println("4.Search Book By Author");
                System.out.println("5.Display Category Books");
                System.out.println("6.Update Copies");
                System.out.println("7.Zero Available Copies");
                System.out.println("8.Exit");

                System.out.println("enter choice");
                int choice=sc.nextInt();

                if(choice==1)
                {
                    System.out.println("enter book id");
                    int id=sc.nextInt();

                    System.out.println("enter book name");
                    String name=sc.next();

                    System.out.println("enter author");
                    String author=sc.next();

                    System.out.println("enter category");
                    String category=sc.next();

                    System.out.println("enter available copies");
                    int copies=sc.nextInt();

                    String query="insert into books values(?,?,?,?,?)";

                    PreparedStatement ps=con.prepareStatement(query);

                    ps.setInt(1,id);
                    ps.setString(2,name);
                    ps.setString(3,author);
                    ps.setString(4,category);
                    ps.setInt(5,copies);

                    ps.executeUpdate();

                    System.out.println("book inserted");
                }

                else if(choice==2)
                {
                    String query="select * from books";

                    Statement st=con.createStatement();

                    ResultSet rs=st.executeQuery(query);

                    while(rs.next())
                    {
                        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getInt(5));
                    }
                }

                else if(choice==3)
                {
                    System.out.println("enter book id");
                    int id=sc.nextInt();

                    String query="select * from books where book_id=?";

                    PreparedStatement ps=con.prepareStatement(query);

                    ps.setInt(1,id);

                    ResultSet rs=ps.executeQuery();

                    while(rs.next())
                    {
                        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getInt(5));
                    }
                }

                else if(choice==4)
                {
                    System.out.println("enter author name");
                    String author=sc.next();

                    String query="select * from books where author=?";

                    PreparedStatement ps=con.prepareStatement(query);

                    ps.setString(1,author);

                    ResultSet rs=ps.executeQuery();

                    while(rs.next())
                    {
                        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getInt(5));
                    }
                }

                else if(choice==5)
                {
                    System.out.println("enter category");
                    String category=sc.next();

                    String query="select * from books where category=?";

                    PreparedStatement ps=con.prepareStatement(query);

                    ps.setString(1,category);

                    ResultSet rs=ps.executeQuery();

                    while(rs.next())
                    {
                        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getInt(5));
                    }
                }

                else if(choice==6)
                {
                    System.out.println("enter book id");
                    int id=sc.nextInt();

                    System.out.println("enter new copies");
                    int copies=sc.nextInt();

                    String query="update books set available_copies=? where book_id=?";

                    PreparedStatement ps=con.prepareStatement(query);

                    ps.setInt(1,copies);
                    ps.setInt(2,id);

                    ps.executeUpdate();

                    System.out.println("updated");
                }

                else if(choice==7)
                {
                    String query="select * from books where available_copies=0";

                    Statement st=con.createStatement();

                    ResultSet rs=st.executeQuery(query);

                    while(rs.next())
                    {
                        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getInt(5));
                    }
                }

                else if(choice==8)
                {
                    System.out.println("thank you");
                    break;
                }

                else
                {
                    System.out.println("invalid choice");
                }
            }
        }
        catch(Exception e)
        {
            System.out.println("Errorrr!!!!!");
        }
    }
}