import java.sql.*;

class App{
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

            String query="insert into students values(101,'Abhi','CSE',20)";

            Statement st = con.createStatement();
            st.executeUpdate(query);
        }
        catch(Exception e){
                System.out.println("Error!!!!");
        }
    }
}