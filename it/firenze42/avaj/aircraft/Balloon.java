package it.firenze42.avaj.aircraft;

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
					printLog("Let's enjoy the good weather and take some pics.");
					this.coordinates.setLongitude(2);
					this.coordinates.setHeight(4);
					break;

				case "RAIN":
					printLog("Damn you rain! You messed up my balloon.");
					this.coordinates.setHeight(-5);
					break;

				case "FOG":
					printLog("It's foggy. I can't see anything!");
					this.coordinates.setHeight(-3);
					break;

				case "SNOW":
					printLog("It's snowing. We're gonna crash.");
					this.coordinates.setHeight(-15);
					break;
			}
		} catch (HeightTooLowException e) {
			printLanding();
			this.weatherTower.unregister(this);
		}
	}
}