package application.data;

import ProblemDomain.Vehicle;
import application.exceptions.DataFormatException;

import java.nio.file.Path;
import java.util.List;

public class VehicleFileRepository {
    public List<Vehicle> load(Path file) throws DataFormatException {
        // TODO: your team reads file + builds list
        throw new UnsupportedOperationException("TODO");
    }

    public void save(Path file, List<Vehicle> vehicles) {
        // TODO: your team persists list back to vehicles.txt format
        throw new UnsupportedOperationException("TODO");
    }
}
