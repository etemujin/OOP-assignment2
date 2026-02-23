package ProblemDomain;

import ProblemDomain.exceptions.VehicleNotAvailableException;

public interface Rentable {
    boolean isAvailable();
    void rent() throws VehicleNotAvailableException;
}
