import java.sql.*;
import java.util.Scanner;

public class HospitalPatientRegistration {

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospitaldb",
                    "root",
                    "root");

            while (true) {

                System.out.println("\n1.Register Patient");
                System.out.println("2.Display All Patients");
                System.out.println("3.Search By Patient ID");
                System.out.println("4.Search By Disease");
                System.out.println("5.Update Doctor");
                System.out.println("6.Delete Patient");
                System.out.println("7.Display Patients By Doctor");
                System.out.println("8.Exit");

                System.out.print("Enter choice : ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        registerPatient();
                        break;

                    case 2:
                        displayPatients();
                        break;

                    case 3:
                        searchById();
                        break;

                    case 4:
                        searchByDisease();
                        break;

                    case 5:
                        updateDoctor();
                        break;

                    case 6:
                        deletePatient();
                        break;

                    case 7:
                        displayByDoctor();
                        break;

                    case 8:
                        System.out.println("Program Closed");
                        System.exit(0);

                    default:
                        System.out.println("Wrong Choice");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void registerPatient() throws SQLException {

        System.out.print("Enter Patient ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease : ");
        String disease = sc.nextLine();

        System.out.print("Enter Doctor Name : ");
        String doctor = sc.nextLine();

        String q = "insert into patients values(?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(q);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);
        ps.setString(4, disease);
        ps.setString(5, doctor);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Patient Registered");
    }

    static void displayPatients() throws SQLException {

        String q = "select * from patients";

        PreparedStatement ps = con.prepareStatement(q);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getInt(3) + " " +
                    rs.getString(4) + " " +
                    rs.getString(5));
        }
    }

    static void searchById() throws SQLException {

        System.out.print("Enter Patient ID : ");
        int id = sc.nextInt();

        String q = "select * from patients where patient_id=?";

        PreparedStatement ps = con.prepareStatement(q);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getInt(3) + " " +
                    rs.getString(4) + " " +
                    rs.getString(5));
        } else {
            System.out.println("Patient Not Found");
        }
    }

    static void searchByDisease() throws SQLException {

        sc.nextLine();
        System.out.print("Enter Disease : ");
        String disease = sc.nextLine();

        String q = "select * from patients where disease=?";

        PreparedStatement ps = con.prepareStatement(q);

        ps.setString(1, disease);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getInt(3) + " " +
                    rs.getString(4) + " " +
                    rs.getString(5));
        }
    }

    static void updateDoctor() throws SQLException {

        System.out.print("Enter Patient ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Doctor Name : ");
        String doctor = sc.nextLine();

        String q = "update patients set doctor_name=? where patient_id=?";

        PreparedStatement ps = con.prepareStatement(q);

        ps.setString(1, doctor);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Doctor Updated");
        else
            System.out.println("Patient Not Found");
    }

    static void deletePatient() throws SQLException {

        System.out.print("Enter Patient ID : ");
        int id = sc.nextInt();

        String q = "delete from patients where patient_id=?";

        PreparedStatement ps = con.prepareStatement(q);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Patient Deleted");
        else
            System.out.println("Patient Not Found");
    }

    static void displayByDoctor() throws SQLException {

        sc.nextLine();
        System.out.print("Enter Doctor Name : ");
        String doctor = sc.nextLine();

        String q = "select * from patients where doctor_name=?";

        PreparedStatement ps = con.prepareStatement(q);

        ps.setString(1, doctor);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getInt(3) + " " +
                    rs.getString(4) + " " +
                    rs.getString(5));
        }
    }
}