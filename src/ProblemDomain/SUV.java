package ProblemDomain;

public class SUV extends Vehicle {

	public SUV(String id, String t, String st, int s, double f, int sts, int y, String dt, double p, int q) {
        super(id, t, st, s, f, sts, y, dt, p, q);
    }

    @Override
    public String toFileString() {
    	return carId + ";" + vehicleType + ";" + subtype + ";" + speed + ";" + fuel + ";" + seats + ";" + year + ";" + driveTrain + ";" + price + ";" + quantity;
    }

    @Override
    public String toString() {
    	return  "Car ID: " + carId + "\nVehicle Type: " + vehicleType + "\nSubtype: " + subtype + "\nSpeed: " + speed + "\nFuel: " + fuel + "\nSeats: " + seats + "\nYear: " + year + "\nDrivetrain: " + driveTrain + "\nPrice: " + price + "\nQuantity: " + quantity;
    }
}
