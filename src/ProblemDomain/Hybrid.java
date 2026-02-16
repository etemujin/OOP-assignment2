package ProblemDomain;

import ProblemDomain.exceptions.VehicleNotAvailableException;

public class Hybrid extends Vehicle {

    // TODO: powertrain + electric range fields and helpers

    public Hybrid() {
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
