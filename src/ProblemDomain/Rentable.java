package ProblemDomain;

import ProblemDomain.exceptions.VehicleNotAvailableException;

public interface Rentable {
    boolean isAvailable();
    int getAvailable();
    void rent() throws VehicleNotAvailableException;
}
