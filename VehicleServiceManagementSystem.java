
import java.util.HashMap;
import java.util.Scanner;

// Custom Exceptions
class VehicleNotFoundException extends Exception {
    VehicleNotFoundException(String msg) {
        super(msg);
    }
}

class DuplicateVehicleException extends Exception {
    DuplicateVehicleException(String msg) {
        super(msg);
    }
}

class InvalidCostException extends Exception {
    InvalidCostException(String msg) {
        super(msg);
    }
}

// Vehicle Class
class Vehicle {

    int id;
    String owner;
    String name;
    String type;
    String service;
    double cost;

    Vehicle(int id, String owner, String name,
            String type, String service, double cost) {

        this.id = id;
        this.owner = owner;
        this.name = name;
        this.type = type;
        this.service = service;
        this.cost = cost;
    }

    void display() {
        System.out.println("Vehicle ID: " + id);
        System.out.println("Owner Name: " + owner);
        System.out.println("Vehicle Name: " + name);
        System.out.println("Vehicle Type: " + type);
        System.out.println("Service Type: " + service);
        System.out.println("Service Cost: " + cost);
        System.out.println("----------------------");
    }
}

public class VehicleServiceManagementSystem {

    static HashMap<Integer, Vehicle> vehicles = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    // 1. Add Vehicle
    static void addVehicle() throws Exception {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (vehicles.containsKey(id)) {
            throw new DuplicateVehicleException("Vehicle ID already exists!");
        }

        System.out.print("Enter Owner Name: ");
        String owner = sc.nextLine();

        System.out.print("Enter Vehicle Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Service Type: ");
        String service = sc.nextLine();

        System.out.print("Enter Service Cost: ");
        double cost = sc.nextDouble();

        if (cost <= 0) {
            throw new InvalidCostException("Invalid Service Cost!");
        }

        Vehicle v = new Vehicle(id, owner, name, type, service, cost);

        vehicles.put(id, v);

        System.out.println("Vehicle Added Successfully!");
    }

    // 2. Display Vehicles
    static void displayVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("No Vehicles Available!");
            return;
        }

        for (Vehicle v : vehicles.values()) {
            v.display();
        }
    }

    // 3. Search Vehicle
    static void searchVehicle() throws VehicleNotFoundException {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();

        if (!vehicles.containsKey(id)) {
            throw new VehicleNotFoundException("Vehicle Not Found!");
        }

        vehicles.get(id).display();
    }

    // 4. Update Vehicle
    static void updateVehicle() throws VehicleNotFoundException, InvalidCostException {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!vehicles.containsKey(id)) {
            throw new VehicleNotFoundException("Vehicle Not Found!");
        }

        Vehicle v = vehicles.get(id);

        System.out.print("Enter New Owner Name: ");
        v.owner = sc.nextLine();

        System.out.print("Enter New Vehicle Name: ");
        v.name = sc.nextLine();

        System.out.print("Enter New Vehicle Type: ");
        v.type = sc.nextLine();

        System.out.print("Enter New Service Type: ");
        v.service = sc.nextLine();

        System.out.print("Enter New Service Cost: ");
        double cost = sc.nextDouble();

        if (cost <= 0) {
            throw new InvalidCostException("Invalid Service Cost!");
        }

        v.cost = cost;

        System.out.println("Vehicle Updated Successfully!");
    }

    // 5. Delete Vehicle
    static void deleteVehicle() throws VehicleNotFoundException {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();

        if (!vehicles.containsKey(id)) {
            throw new VehicleNotFoundException("Vehicle Not Found!");
        }

        vehicles.remove(id);

        System.out.println("Vehicle Deleted Successfully!");
    }

    // 6. Search By Service Type
    static void searchByService() {

        sc.nextLine();

        System.out.print("Enter Service Type: ");
        String service = sc.nextLine();

        boolean found = false;

        for (Vehicle v : vehicles.values()) {

            if (v.service.equalsIgnoreCase(service)) {
                v.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Vehicle Found!");
        }
    }

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {
            try {

                System.out.println("\n===== VEHICLE SERVICE MANAGEMENT =====");
                System.out.println("1. Add Vehicle");
                System.out.println("2. Display Vehicles");
                System.out.println("3. Search Vehicle");
                System.out.println("4. Update Vehicle");
                System.out.println("5. Delete Vehicle");
                System.out.println("6. Search By Service");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        addVehicle();
                        break;

                    case 2:
                        displayVehicles();
                        break;

                    case 3:
                        searchVehicle();
                        break;

                    case 4:
                        updateVehicle();
                        break;

                    case 5:
                        deleteVehicle();
                        break;

                    case 6:
                        searchByService();
                        break;

                    case 7:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (VehicleNotFoundException |
                     DuplicateVehicleException |
                     InvalidCostException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Please Enter Valid Input!");
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}
