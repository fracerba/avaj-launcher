package it.firenze42.avaj.aircraft;

// class Helicopter
// {
// +Helicopter(long p_id, string p_name, Coordinates p_coordinate)
// +void updateConditions()
// }

import it.firenze42.avaj.simulator.Coordinates;
import it.firenze42.avaj.exceptions.HeightTooLowException;

public class Helicopter extends Aircraft {
	public Helicopter(long p_id, String p_name, Coordinates p_coordinate) {
		super(p_id, p_name, p_coordinate);
	}

	@Override
	public void updateConditions() {
		String weather = this.weatherTower.getWeather(this.coordinates);
		try {
			switch (weather) {
				case "SUN":
					this.coordinates.setLongitude(10);
					this.coordinates.setHeight(2);
					printLog("This is hot.");
					break;

				case "RAIN":
					this.coordinates.setLongitude(5);
					printLog("It's raining cats and dogs!");
					break;

				case "FOG":
					this.coordinates.setLongitude(1);
					printLog("The fog is thick.");
					break;

				case "SNOW":
					this.coordinates.setHeight(-12);
					printLog("My rotor is going to freeze!");
					break;
			}
		} catch (HeightTooLowException e) {
			printLanding();
			this.weatherTower.unregister(this);
		}
	}
}
