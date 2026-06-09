import java.util.ArrayList;
import java.util.Scanner;

class Vehicle {
    private int id;
    private String name;
    private boolean rented;

    Vehicle(int id, String name) {
        this.id = id;
        this.name = name;
        this.rented = false;
    }

    public int getId() {
        return id;
    }

    public boolean isRented() {
        return rented;
    }

    public void rentVehicle() {
        rented = true;
    }

    public void returnVehicle() {
        rented = false;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Status: " + (rented ? "Rented" : "Available"));
    }
}

class Car extends Vehicle {
    Car(int id, String name) {
        super(id, name);
    }

    @Override
    public void display() {
        System.out.println("Type: Car");
        super.display();
    }
}

class Bike extends Vehicle {
    Bike(int id, String name) {
        super(id, name);
    }

    @Override
    public void display() {
        System.out.println("Type: Bike");
        super.display();
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Vehicle> vehicles = new ArrayList<>();

        while (true) {

            System.out.println("\n===== Vehicle Rental System =====");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View Vehicles");
            System.out.println("3. Rent Vehicle");
            System.out.println("4. Return Vehicle");
            System.out.println("5. Delete Vehicle");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("1. Car");
                    System.out.println("2. Bike");
                    System.out.print("Choose Vehicle Type: ");
                    int type = sc.nextInt();

                    System.out.print("Enter Vehicle ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Vehicle Name: ");
                    String name = sc.nextLine();

                    if (type == 1) {
                        vehicles.add(new Car(id, name));
                    } else if (type == 2) {
                        vehicles.add(new Bike(id, name));
                    } else {
                        System.out.println("Invalid Vehicle Type!");
                    }

                    System.out.println("Vehicle Added Successfully!");
                    break;

                case 2:
                    if (vehicles.isEmpty()) {
                        System.out.println("No Vehicles Available.");
                    } else {
                        for (Vehicle v : vehicles) {
                            v.display();
                            System.out.println("------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Vehicle ID: ");
                    int rentId = sc.nextInt();

                    boolean rented = false;

                    for (Vehicle v : vehicles) {
                        if (v.getId() == rentId) {

                            if (!v.isRented()) {
                                v.rentVehicle();
                                System.out.println("Vehicle Rented Successfully!");
                            } else {
                                System.out.println("Vehicle Already Rented.");
                            }

                            rented = true;
                            break;
                        }
                    }

                    if (!rented) {
                        System.out.println("Vehicle Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Vehicle ID: ");
                    int returnId = sc.nextInt();

                    boolean returned = false;

                    for (Vehicle v : vehicles) {
                        if (v.getId() == returnId) {

                            if (v.isRented()) {
                                v.returnVehicle();
                                System.out.println("Vehicle Returned Successfully!");
                            } else {
                                System.out.println("Vehicle Already Available.");
                            }

                            returned = true;
                            break;
                        }
                    }

                    if (!returned) {
                        System.out.println("Vehicle Not Found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Vehicle ID: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for (int i = 0; i < vehicles.size(); i++) {
                        if (vehicles.get(i).getId() == deleteId) {
                            vehicles.remove(i);
                            deleted = true;
                            System.out.println("Vehicle Deleted Successfully!");
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Vehicle Not Found.");
                    }
                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}