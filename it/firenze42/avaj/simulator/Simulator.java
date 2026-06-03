package it.firenze42.avaj.simulator;

import java.io.File;
import java.util.Scanner;
import it.firenze42.avaj.factories.AircraftFactory;
import it.firenze42.avaj.weather.WeatherTower;

public class Simulator {
	public static void main(String[] args) {
		if (args.length != 1) {
			System.out.println("Error: Invalid number of arguments.");
			System.out.println("Usage: java Simulator <scenario_file>");
			return;
		}

		File file = new File (args[0]);
		if (!file.exists()) {
			System.out.println("Error: File does not exist.");
			return;
		}
		if (!file.canRead()) {
			System.out.println("Error: Cannot read file.");
			return;
		}
		if (file.length() == 0) {
			System.out.println("Error: File is empty");
			return;
		}

		WeatherTower weatherTower = new WeatherTower();
		AircraftFactory factory = AircraftFactory.getFactory();
		long simulations = 0;

		// to-do

		return;
	}
}
