package application;

import ProblemDomain.Vehicle;
import ProblemDomain.exceptions.VehicleNotAvailableException;
import application.data.VehicleFileRepository;
import application.exceptions.DataFormatException;
import application.exceptions.InvalidCarIdException;
import application.exceptions.VehicleNotFoundException;

import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class DriveMastersApp {
	
	private static final Path FILE_PATH = Path.of("vehicles.txt");
    
    public static void main(String[] args) {
        // TODO: your team writes menu + calls inventory/repo
//        System.out.println("TODO: DriveMastersApp");
    	
    	VehicleFileRepository repo = new VehicleFileRepository();
        VehicleInventory inventory = new VehicleInventory();

        try {
            inventory.setVehicles(repo.load(FILE_PATH));
        } catch (DataFormatException e) {
            System.out.println("Failed to load vehicles.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();

            System.out.print("Enter option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    handlePurchase(sc, inventory);
                    break;

                case 2:
                    handleFindByType(sc, inventory);
                    break;

                case 3:
                    handleFindBySubtype(sc, inventory);
                    break;

                case 4:
                    handleRandom(sc, inventory);
                    break;

                case 5:
                    repo.save(FILE_PATH, inventory.getVehicles());
                    System.out.println("Saving Vehicles... Done!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("Welcome to DriveMasters");
        System.out.println("Please choose any option below");
        System.out.println("---------------------------------");
        System.out.println("1\tPurchase Vehicle");
        System.out.println("2\tFind Vehicle by Type");
        System.out.println("3\tDisplay Vehicles by Subtype");
        System.out.println("4\tProduce Random Vehicles List");
        System.out.println("5\tSave & Exit");
        System.out.println();
    }

    private static void handlePurchase(Scanner sc, VehicleInventory inventory) {
        try {
            System.out.print("Enter CarId: ");
            String id = sc.nextLine();

            Vehicle v = inventory.rentByCarId(id);
            System.out.println();
            System.out.println(inventory.buildCheckoutSuccessMessage(v));
            System.out.println();

        } catch (InvalidCarIdException | VehicleNotFoundException | VehicleNotAvailableException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleFindByType(Scanner sc, VehicleInventory inventory) {
        System.out.print("Enter vehicle type to search for: (Sedan, SUV, Hatchback, Pickup Truck and Hybrid car) ");
        String type = sc.nextLine();

        System.out.println("Matching vehicles:");
        for (Vehicle v : inventory.getVehicles()) {
            if (v.getVehicleType().equalsIgnoreCase(type)) {
                System.out.println(v);
                System.out.println();
            }
        }
    }

    private static void handleFindBySubtype(Scanner sc, VehicleInventory inventory) {
        System.out.println("#\tSub Type");
        System.out.println("1\tSedan");
        System.out.println("2\tHatchBack");
        System.out.println("3\tSUV");
        System.out.println("4\tHybrid");
        System.out.println("5\tPickup Truck");
        System.out.println();

        System.out.print("Enter type of vehicle: ");
        int opt = Integer.parseInt(sc.nextLine());

        System.out.println();

        switch (opt) {
            case 1: // Sedan
                System.out.print("Enter a format (L for Large/Spacious trunk, S for Small Trunk, or M for Moderate Trunk): ");
                String trunk = sc.nextLine();

                System.out.println("\nMatching Vehicles:");
                for (Vehicle v : inventory.getVehicles()) {
                    if (v instanceof ProblemDomain.Sedan) {
                        ProblemDomain.Sedan s = (ProblemDomain.Sedan) v;
                        if (s.toString().toUpperCase().contains("TRUNK SIZE: " + trunk.toUpperCase())) {
                            System.out.println(s);
                            System.out.println();
                        }
                    }
                }
                break;

            case 2: // HatchBack
                System.out.print("Enter HatchType (S for Standard Liftgate, T for Split Liftgate, P for Power Liftgate): ");
                String hatch = sc.nextLine();

                System.out.println("\nMatching Vehicles:");
                for (Vehicle v : inventory.getVehicles()) {
                    if (v instanceof ProblemDomain.Hatchback) {
                        ProblemDomain.Hatchback h = (ProblemDomain.Hatchback) v;
                        if (h.toString().toUpperCase().contains("HATCH TYPE: " + hatch.toUpperCase())) {
                            System.out.println(h);
                            System.out.println();
                        }
                    }
                }
                break;

            case 3: // SUV
                System.out.print("Enter Drivetrain (AWD for All Wheel Drive, 4WD for Four Wheel Drive): ");
                String drive = sc.nextLine();

                System.out.println("\nMatching Vehicles:");
                for (Vehicle v : inventory.getVehicles()) {
                    if (v instanceof ProblemDomain.SUV) {
                        if (v.getVehicleType().equalsIgnoreCase("SUV")
                                && v.toString().toUpperCase().contains("DRIVETRAIN: " + drive.toUpperCase())) {
                            System.out.println(v);
                            System.out.println();
                        }
                    }
                }
                break;

            case 4: // Hybrid
                System.out.print("Enter a PowerTrain (E for Series Hybrid , A for Parallel Hybrid, PHEV for Plug-in Hybrid): ");
                String power = sc.nextLine();

                System.out.println("\nMatching Vehicles:");
                for (Vehicle v : inventory.getVehicles()) {
                    if (v instanceof ProblemDomain.Hybrid) {
                        ProblemDomain.Hybrid h = (ProblemDomain.Hybrid) v;
                        if (h.toString().toUpperCase().contains("POWER TRAIN: " + power.toUpperCase())) {
                            System.out.println(h);
                            System.out.println();
                        }
                    }
                }
                break;

            case 5: // Pickup Truck
                System.out.print("Enter CargoBeds (SB for Short Beds , EB for Extended Beds, DB for Dump Beds): ");
                String cargo = sc.nextLine();

                System.out.println("\nMatching Vehicles:");
                for (Vehicle v : inventory.getVehicles()) {
                    if (v instanceof ProblemDomain.PickupTruck) {
                        ProblemDomain.PickupTruck p = (ProblemDomain.PickupTruck) v;
                        if (p.toString().toUpperCase().contains("CARGO BED: " + cargo.toUpperCase())) {
                            System.out.println(p);
                            System.out.println();
                        }
                    }
                }
                break;

            default:
                System.out.println("Invalid type.");
        }
    }

    private static void handleRandom(Scanner sc, VehicleInventory inventory) {
        System.out.print("Enter number of vehicles to display: ");
        int n = Integer.parseInt(sc.nextLine());

        List<Vehicle> list = inventory.getVehicles();
        Collections.shuffle(list, new Random());

        System.out.println("Random Vehicles:");
        for (int i = 0; i < n && i < list.size(); i++) {
            System.out.println(list.get(i));
            System.out.println("----------------------------------");
        }
    }
}
