package ProblemDomain;

public class Hybrid extends Vehicle {
	
	protected String powerTrain;
	protected int electricRange;
	
    public Hybrid(String id, String t, String st, int s, double f, int sts, int y, String dt, double p, int q, String pt, int er) {
        super(id, t, st, s, f, sts, y, dt, p, q);
        powerTrain = pt;
        electricRange = er;
    }

    @Override
    public String toFileString() {
    	return carId + ";" + vehicleType + ";" + subtype + ";" + speed + ";" + fuel + ";" + seats + ";" + year + ";" + driveTrain + ";" + price + ";" + quantity + ";" + powerTrain + ";" + electricRange;
    }

    @Override
    public String toString() {
    	return  "Car ID: " + carId + "\nVehicle Type: " + vehicleType + "\nSubtype: " + subtype + "\nSpeed: " + speed + "\nFuel: " + fuel + "\nSeats: " + seats + "\nYear: " + year + "\nDrivetrain: " + driveTrain + "\nPrice: " + price + "\nQuantity: " + quantity + "\nPower Train: " + powerTrain + "\nElectric Range: " + electricRange;
    }
}
