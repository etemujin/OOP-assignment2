package ProblemDomain;

public class PickupTruck extends Vehicle {

    protected String cargoBed;
    protected int cargoCapacity;

	public PickupTruck(String id, String t, String st, int s, double f, int sts, int y, String dt, double p, int q, String cb, int cc) {
        super(id, t, st, s, f, sts, y, dt, p, q);
        cargoBed = cb;
        cargoCapacity = cc;
    }

    @Override
    public String toFileString() {
    	return carId + ";" + vehicleType + ";" + subtype + ";" + speed + ";" + fuel + ";" + seats + ";" + year + ";" + driveTrain + ";" + price + ";" + quantity + ";" + cargoBed + ";" + cargoCapacity;
    }

    @Override
    public String toString() {
    	return  "Car ID: " + carId + "\nVehicle Type: " + vehicleType + "\nSubtype: " + subtype + "\nSpeed: " + speed + "\nFuel: " + fuel + "\nSeats: " + seats + "\nYear: " + year + "\nDrivetrain: " + driveTrain + "\nPrice: " + price + "\nQuantity: " + quantity + "\nCargo Bed: " + cargoBed + "\nCargo Capacity: " + cargoCapacity;
    }
}
