import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3030/rental",
            "root",
            "123457689121@Abhi-"
        );
    }
}

abstract class Vehicle {
    private int vehicleId;
    private String vehicleName;
    private String vehicleType;
    private double rentPerDay;
    private String availability;

    Vehicle(int vehicleId, String vehicleName, String vehicleType,
            double rentPerDay, String availability) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.vehicleType = vehicleType;
        this.rentPerDay = rentPerDay;
        this.availability = availability;
    }

    int getVehicleId() {
        return vehicleId;
    }

    String getVehicleName() {
        return vehicleName;
    }

    String getVehicleType() {
        return vehicleType;
    }

    double getRentPerDay() {
        return rentPerDay;
    }

    String getAvailability() {
        return availability;
    }

    abstract double calculateRent(int days);
}

class Car extends Vehicle {
    Car(int id, String name, double rent, String availability) {
        super(id, name, "Car", rent, availability);
    }

    @Override
    double calculateRent(int days) {
        return getRentPerDay() * days;
    }
}

class Bike extends Vehicle {
    Bike(int id, String name, double rent, String availability) {
        super(id, name, "Bike", rent, availability);
    }

    @Override
    double calculateRent(int days) {
        return getRentPerDay() * days;
    }
}

class Truck extends Vehicle {
    Truck(int id, String name, double rent, String availability) {
        super(id, name, "Truck", rent, availability);
    }

    @Override
    double calculateRent(int days) {
        return getRentPerDay() * days;
    }
}

class VehicleDAO {
    void insertVehicle(Vehicle vehicle) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, vehicle.getVehicleId());
        ps.setString(2, vehicle.getVehicleName());
        ps.setString(3, vehicle.getVehicleType());
        ps.setDouble(4, vehicle.getRentPerDay());
        ps.setString(5, vehicle.getAvailability());

        ps.executeUpdate();
        System.out.println("Vehicle inserted successfully.");

        con.close();
    }

    void displayAvailableVehicles() throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM vehicles WHERE availability = 'Available'";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                rs.getInt("vehicleId") + " | " +
                rs.getString("vehicleName") + " | " +
                rs.getString("vehicleType") + " | " +
                rs.getDouble("rentPerDay") + " | " +
                rs.getString("availability")
            );
        }

        con.close();
    }

    void searchVehicle(int vehicleId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM vehicles WHERE vehicleId = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, vehicleId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("ID: " + rs.getInt("vehicleId"));
            System.out.println("Name: " + rs.getString("vehicleName"));
            System.out.println("Type: " + rs.getString("vehicleType"));
            System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
            System.out.println("Availability: " + rs.getString("availability"));
        } else {
            System.out.println("Vehicle not found.");
        }

        con.close();
    }

    void updateAvailability(int vehicleId, String availability) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE vehicles SET availability = ? WHERE vehicleId = ?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, availability);
        ps.setInt(2, vehicleId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Vehicle availability updated.");
        } else {
            System.out.println("Vehicle not found.");
        }

        con.close();
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        VehicleDAO dao = new VehicleDAO();

        while (true) {
            System.out.println("\n1. Add Vehicle");
            System.out.println("2. Display Available Vehicles");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Rent Vehicle");
            System.out.println("5. Calculate Rental Charges");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Vehicle ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Vehicle Name: ");
                String name = sc.nextLine();

                System.out.println("1. Car  2. Bike  3. Truck");
                System.out.print("Choose vehicle type: ");
                int type = sc.nextInt();

                System.out.print("Rent Per Day: ");
                double rent = sc.nextDouble();

                Vehicle vehicle;

                if (type == 1) {
                    vehicle = new Car(id, name, rent, "Available");
                } else if (type == 2) {
                    vehicle = new Bike(id, name, rent, "Available");
                } else {
                    vehicle = new Truck(id, name, rent, "Available");
                }

                dao.insertVehicle(vehicle);

            } else if (choice == 2) {
                dao.displayAvailableVehicles();

            } else if (choice == 3) {
                System.out.print("Enter Vehicle ID: ");
                int id = sc.nextInt();
                dao.searchVehicle(id);

            } else if (choice == 4) {
                System.out.print("Enter Vehicle ID to rent: ");
                int id = sc.nextInt();
                dao.updateAvailability(id, "Rented");

            } else if (choice == 5) {
                System.out.println("1. Car  2. Bike  3. Truck");
                System.out.print("Choose vehicle type: ");
                int type = sc.nextInt();

                System.out.print("Rent Per Day: ");
                double rent = sc.nextDouble();

                System.out.print("Number of Days: ");
                int days = sc.nextInt();

                Vehicle vehicle;

                if (type == 1) {
                    vehicle = new Car(0, "", rent, "Available");
                } else if (type == 2) {
                    vehicle = new Bike(0, "", rent, "Available");
                } else {
                    vehicle = new Truck(0, "", rent, "Available");
                }

                System.out.println("Total Rent: " + vehicle.calculateRent(days));

            } else if (choice == 6) {
                break;
            }
        }

        sc.close();
    }
}