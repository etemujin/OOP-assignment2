package application;

import ProblemDomain.Vehicle;
import ProblemDomain.exceptions.VehicleNotAvailableException;
import application.exceptions.VehicleNotFoundException;
import application.exceptions.InvalidCarIdException;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class VehicleInventory {
    
    private final List<Vehicle> vehicles;

    public VehicleInventory() {
        this.vehicles = new ArrayList<>();
    }

    public VehicleInventory(List<Vehicle> vehicles) {
        this.vehicles = new ArrayList<>(vehicles);
        if (vehicles != null) {
            this.vehicles.addAll(vehicles);
        }
    }
    public List<Vehicle> getVehicles() {
        return vehicles;
    }
    public List<Vehicle> getVehiclesReadOnly() {
        return Collections.unmodifiableList(vehicles);
    }
    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles.clear();
        if (vehicles != null) {
            this.vehicles.addAll(vehicles);
        }
    }
    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null) {
            vehicles.add(vehicle);
        }
    }
    public boolean isValidCarId(String carId) {
        if (carId == null) return false;
        return carId.trim().matches("\\d{9}");
    }
    public Vehicle findByCarId(String carId)
            throws InvalidCarIdException, VehicleNotFoundException {

        String normalizedId = normalizeAndValidateCarId(carId);

        for (Vehicle vehicle : vehicles) {
            if (vehicle != null && normalizedId.equals(vehicle.getCarId())) {
                return vehicle;
            }
        }

        throw new VehicleNotFoundException(
                "No vehicle found with CarID: " + normalizedId);
    }
    public Vehicle rentByCarId(String carId)
            throws InvalidCarIdException, VehicleNotFoundException, VehicleNotAvailableException {

        Vehicle vehicle = findByCarId(carId);

        vehicle.rent();

        return vehicle;
    }

    public String buildCheckoutSuccessMessage(Vehicle vehicle) {
        if (vehicle == null) {
            return "Vehicle has been checked out.";
        }
        try {
            String label = vehicle.getVehicleType() + " " + vehicle.getSubtype();
            return "The Vehicle \"" + label + "\" has been checked out.";
        } catch (Exception e) {
            return "The vehicle has been checked out.";
        }
    }

    private String normalizeAndValidateCarId(String carId) throws InvalidCarIdException {
        if (carId == null) {
            throw new InvalidCarIdException("CarID cannot be null.");
        }

        String normalizedId = carId.trim();

        if (!isValidCarId(normalizedId)) {
            throw new InvalidCarIdException("CarID must be exactly 9 digits.");
        }

        return normalizedId;
    }
}
