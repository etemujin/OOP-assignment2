package ProblemDomain;

import ProblemDomain.exceptions.VehicleNotAvailableException;

public abstract class Vehicle implements Rentable {

	protected String carId;
	protected String vehicleType;
	protected String subtype;
	protected int speed;
	protected double fuel;
	protected int seats;
	protected int year;
	protected String driveTrain;
	protected double price;
	protected int quantity;

    public Vehicle(String id, String t, String st, int s, double f, int sts, int y, String dt, double p, int q) {
    	carId = id;
        vehicleType = t;
        subtype = st;
        speed = s;
        fuel = f;
        seats = sts;
        year = y;
        driveTrain = dt;
        price = p;
        quantity = q;
    }
    
    public String getCarId() {
    	return carId;
    }
    public String getVehicleType() {
    	return vehicleType;
    }
    public String getSubtype() {
    	return subtype;
    }
    public int getQuantity() {
    	return quantity;
    }
    
    public boolean isAvailable() {
    	if (quantity > 0) {
    		return true;
    	} else {
    		return false;
    	}
    }
    
    public void rent() throws VehicleNotAvailableException {
    	if (quantity > 0) {
    		quantity -= 1;;
    	} else {
    		throw new VehicleNotAvailableException("Vehicle not available"); 
    	}
    }

    public abstract String toFileString();
    
    @Override
    public abstract String toString();
}
