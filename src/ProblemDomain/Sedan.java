package ProblemDomain;

import ProblemDomain.exceptions.VehicleNotAvailableException;

public class Sedan extends Vehicle {

    // TODO: trunk size code field (L/S/M) and any helpers

    public Sedan() {
        super();
        // TODO
    }

    @Override
    public boolean isAvailable() { throw new UnsupportedOperationException("TODO"); }

    @Override
    public int getAvailable() { throw new UnsupportedOperationException("TODO"); }

    @Override
    public void rent() throws VehicleNotAvailableException { throw new UnsupportedOperationException("TODO"); }

    @Override
    public String toFileString() { throw new UnsupportedOperationException("TODO"); }

    @Override
    public String toString() { throw new UnsupportedOperationException("TODO"); }
}
