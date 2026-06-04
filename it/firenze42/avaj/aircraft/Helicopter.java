package it.firenze42.avaj.aircraft;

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
					printLog("This is hot.");
					this.coordinates.setLongitude(10);
					this.coordinates.setHeight(2);
					break;

				case "RAIN":
					printLog("It's raining cats and dogs!");
					this.coordinates.setLongitude(5);
					break;

				case "FOG":
					printLog("The fog is thick.");
					this.coordinates.setLongitude(1);
					break;

				case "SNOW":
					printLog("My rotor is going to freeze!");
					this.coordinates.setHeight(-12);
					break;
			}
		} catch (HeightTooLowException e) {
			printLanding();
			this.weatherTower.unregister(this);
		}
	}
}
