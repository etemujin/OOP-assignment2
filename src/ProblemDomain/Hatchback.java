package ProblemDomain;

import ProblemDomain.exceptions.VehicleNotAvailableException;

public class Hatchback extends Vehicle {

    // TODO: hatch type code field (S/T/P) and any helpers

    public Hatchback() {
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
