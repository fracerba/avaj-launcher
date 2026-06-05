package it.firenze42.avaj.simulator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import it.firenze42.avaj.factories.AircraftFactory;
import it.firenze42.avaj.weather.WeatherTower;
import it.firenze42.avaj.weather.Logger;
import it.firenze42.avaj.aircraft.Flyable;
import it.firenze42.avaj.exceptions.InvalidAircraftTypeException;

public class Simulator {
	private static void printError(String message) {
		System.out.println("Error: " + message);
	}

	private static String checkFile(File file) {
		if (!file.exists())
			return ("File does not exist.");
		if (!file.isFile())
			return ("Not a valid file.");
		if (!file.canRead())
			return ("Cannot read file.");
		if (file.length() == 0)
			return ("File is empty");
		return (null);
	}	

	public static void main(String[] args) {
		if (args.length != 1) {
			printError("Invalid number of arguments.");
			System.out.println("Usage: java Simulator <scenario_file>");
			return;
		}

		File file = new File (args[0]);
		String error = checkFile(file);
		if (error != null) {
			printError(error);
			return;
		}

		AircraftFactory factory = AircraftFactory.getFactory();
		long simulations = 0;
		ArrayList<Flyable> flyables = new ArrayList<>();

		try (Scanner read = new Scanner (file)) {
			if (read.hasNextLine()) {
				try {
					simulations = Long.parseLong(read.nextLine().trim());
					if (simulations <= 0) {
						printError("Number of simulations must be a positive number.");
						return;
					}
				} catch (NumberFormatException e) {
					printError("Missing or Invalid number of simulations.");
					return;
				}
			}
			while (read.hasNextLine()) {
				String line = read.nextLine().trim();
				if (line.isEmpty())
					continue;
				try {
					String[] parts = line.split("\\s+");
					if (parts.length != 5) {
						printError("Invalid scenario line: \"" + line + "\"");
						return;
					}
					String type = parts[0];
					String name = parts[1];

					int longitude = Integer.parseInt(parts[2]);
					int latitude = Integer.parseInt(parts[3]);
					int height = Integer.parseInt(parts[4]);

					Coordinates coordinates = new Coordinates(longitude, latitude, height);
					flyables.add(factory.newAircraft(type, name, coordinates));
				} catch (NumberFormatException e) {
					printError("Invalid coordinates in line: \"" + line + "\"");
					return;
				} catch (InvalidAircraftTypeException e) {
					printError(e.getMessage() + " in line: \"" + line + "\"");
					return;
				} catch (RuntimeException e) {
					printError("Invalid coordinates in line: \"" + line + "\" (" + e.getMessage() + ")");
					return;
				}
			}
		} catch (Exception e) {
			printError(e.getMessage());
			return;
		}

		try (FileWriter writer = new FileWriter("simulation.txt")) {
			WeatherTower weatherTower = new WeatherTower();
			Logger.getLogger().init(writer);
			for (Flyable flyable : flyables) {
				flyable.registerTower(weatherTower);
			}
			for (long i = 0; i < simulations; i++) {
				weatherTower.changeWeather();
			}
		} catch (IOException e) {
			System.out.println("Error creating simulation file: " + e.getMessage());
		}
		return;
	}
}
