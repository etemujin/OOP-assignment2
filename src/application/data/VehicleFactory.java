package application.data;

import ProblemDomain.Vehicle;
import ProblemDomain.*;
import application.exceptions.DataFormatException;

public class VehicleFactory {
    public static Vehicle fromLine(String line) throws DataFormatException {
        // TODO: your team parses semicolon format + decides type via CarID first digit
//        throw new UnsupportedOperationException("TODO");
    	
    	try {
            String[] parts = line.split(";");

            String carId = parts[0];
            char typeDigit = carId.charAt(0);

            String vehicleType = parts[1];
            String subtype = parts[2];
            int speed = Integer.parseInt(parts[3]);
            double fuel = Double.parseDouble(parts[4]);
            int seats = Integer.parseInt(parts[5]);
            int year = Integer.parseInt(parts[6]);
            String driveTrain = parts[7];
            double price = Double.parseDouble(parts[8]);
            int quantity = Integer.parseInt(parts[9]);

            switch (typeDigit) {
                case '1': // Sedan
                    String trunkSize = parts[10];
                    return new Sedan(carId, vehicleType, subtype, speed, fuel, seats, year,
                            driveTrain, price, quantity, trunkSize);

                case '2': // Hatchback
                    String hatchType = parts[10];
                    return new Hatchback(carId, vehicleType, subtype, speed, fuel, seats, year,
                            driveTrain, price, quantity, hatchType);

                case '3': // SUV
                    return new SUV(carId, vehicleType, subtype, speed, fuel, seats, year,
                            driveTrain, price, quantity);

                case '4':
                case '5': // Hybrid
                    String powerTrain = parts[10];
                    int electricRange = Integer.parseInt(parts[11]);
                    return new Hybrid(carId, vehicleType, subtype, speed, fuel, seats, year,
                            driveTrain, price, quantity, powerTrain, electricRange);

                case '6': // Pickup Truck
                    String cargoBed = parts[10];
                    int cargoCapacity = Integer.parseInt(parts[11]);
                    return new PickupTruck(carId, vehicleType, subtype, speed, fuel, seats, year,
                            driveTrain, price, quantity, cargoBed, cargoCapacity);

                default:
                    throw new DataFormatException("Unknown vehicle type for CarID: " + carId);
            }

        } catch (Exception e) {
            throw new DataFormatException("Invalid line format: " + line);
        }
    	
    }
}
