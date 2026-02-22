package ProblemDomain.exceptions;

public class VehicleNotAvailableException extends Exception {
    public VehicleNotAvailableException(String message) {
        super(message);
    }
    public VehicleNotAvailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
