import java.sql.*;

class App1{
    public static void main(String[] args) {
        //url
        String url="jdbc:mysql://localhost:3030/student";
        //username
        String username="root";
        //password
        String password="123457689121@Abhi-";
        
        try{
            //est connn
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("conn is sucessfulllll");

            String query="insert into students values(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1,102);
            ps.setString(2,"Saran");
            ps.setString(3,"CSE");
            ps.setInt(4,20);

            ps.executeUpdate();


        }
        catch(Exception e){
                System.out.println("Error!!!!");
        }
    }
}