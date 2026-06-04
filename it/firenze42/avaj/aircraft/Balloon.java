package it.firenze42.avaj.aircraft;

// class Balloon
// {
// +Balloon(long p_id, string p_name, Coordinates p_coordinate)
// +void updateConditions()
// }

import it.firenze42.avaj.simulator.Coordinates;
import it.firenze42.avaj.exceptions.HeightTooLowException;

public class Balloon extends Aircraft {
	public Balloon(long p_id, String p_name, Coordinates p_coordinate) {
		super(p_id, p_name, p_coordinate);
	}

	@Override
	public void updateConditions() {
		String weather = this.weatherTower.getWeather(this.coordinates);
		try {
			switch (weather) {
				case "SUN":
					this.coordinates.setLongitude(2);
					this.coordinates.setHeight(4);
					printLog("Let's enjoy the good weather and take some pics.");
					break;

				case "RAIN":
					this.coordinates.setHeight(-5);
					printLog("Damn you rain! You messed up my balloon.");
					break;

				case "FOG":
					this.coordinates.setHeight(-3);
					printLog("It's foggy. I can't see anything!");
					break;

				case "SNOW":
					this.coordinates.setHeight(-15);
					printLog("It's snowing. We're gonna crash.");
					break;
			}
		} catch (HeightTooLowException e) {
			printLanding();
			this.weatherTower.unregister(this);
		}
	}
}