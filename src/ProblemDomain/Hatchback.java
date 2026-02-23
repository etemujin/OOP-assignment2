package ProblemDomain;

public class Hatchback extends Vehicle {
	
	protected String hatchType;

	public Hatchback(String id, String t, String st, int s, double f, int sts, int y, String dt, double p, int q, String ht) {
		super(id, t, st, s, f, sts, y, dt, p, q);
		hatchType = ht;
	}

    @Override
    public String toFileString() {
    	return carId + ";" + vehicleType + ";" + subtype + ";" + speed + ";" + fuel + ";" + seats + ";" + year + ";" + driveTrain + ";" + price + ";" + quantity + ";" + hatchType;
    }

    @Override
    public String toString() {
    	return  "Car ID: " + carId + "\nVehicle Type: " + vehicleType + "\nSubtype: " + subtype + "\nSpeed: " + speed + "\nFuel: " + fuel + "\nSeats: " + seats + "\nYear: " + year + "\nDrivetrain: " + driveTrain + "\nPrice: " + price + "\nQuantity: " + quantity + "\nHatch Type: " + hatchType;
    }
}
