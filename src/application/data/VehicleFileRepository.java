package application.data;

import ProblemDomain.Vehicle;
import application.exceptions.DataFormatException;

import java.nio.file.Path;
import java.util.List;
import ProblemDomain.*;
import application.exceptions.DataFormatException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class VehicleFileRepository {
	public List<Vehicle> load(Path file) throws DataFormatException {
		// TODO: your team reads file + builds list
//        throw new UnsupportedOperationException("TODO");

		List<Vehicle> vehicles = new ArrayList<>();

		try {
			List<String> lines = Files.readAllLines(file);

			for (String line : lines) {
				if (line.trim().isEmpty())
					continue;

				Vehicle v = VehicleFactory.fromLine(line);
				vehicles.add(v);
			}

		} catch (IOException e) {
			throw new DataFormatException("Error reading file.");
		}

		return vehicles;
	}

	public void save(Path file, List<Vehicle> vehicles) {
		// TODO: your team persists list back to vehicles.txt format
//        throw new UnsupportedOperationException("TODO");

		List<String> lines = new ArrayList<>();

		for (Vehicle v : vehicles) {
			lines.add(v.toFileString());
		}

		try {
			Files.write(file, lines);
		} catch (IOException e) {
			System.out.println("Error saving file.");
		}
	}
}
