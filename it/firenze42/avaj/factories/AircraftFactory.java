package it.firenze42.avaj.factories;

import it.firenze42.avaj.aircraft.Flyable;
import it.firenze42.avaj.aircraft.Helicopter;
import it.firenze42.avaj.aircraft.JetPlane;
import it.firenze42.avaj.aircraft.Balloon;
import it.firenze42.avaj.simulator.Coordinates;
import it.firenze42.avaj.exceptions.InvalidAircraftTypeException;

// class AircraftFactory <<Singleton>>
// {
// +Flyable* newAircraft(string p_type, string p_name, Coordinates p_coordinates)
// }

public class AircraftFactory {
	private static AircraftFactory aircraftFactory = null;
	private long id = 0;

	private AircraftFactory() {}

	public static AircraftFactory getFactory() {
		if (aircraftFactory == null) {
			aircraftFactory = new AircraftFactory();
		}
		return aircraftFactory;
	}

	public Flyable newAircraft(String p_type, String p_name, Coordinates p_coordinates) {
		Flyable flyable = null;

		id++;
		switch (p_type) {
			case "Helicopter":
				flyable = new Helicopter(id, p_name, p_coordinates);
				break;

			case "JetPlane":
				flyable = new JetPlane(id, p_name, p_coordinates);
				break;

			case "Balloon":
				flyable = new Balloon(id, p_name, p_coordinates);
				break;

			default:
				throw new InvalidAircraftTypeException(p_type);
		}
		return flyable;
	}
}
