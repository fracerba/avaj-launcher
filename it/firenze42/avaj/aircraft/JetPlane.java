package it.firenze42.avaj.aircraft;

import it.firenze42.avaj.simulator.Coordinates;
import it.firenze42.avaj.exceptions.HeightTooLowException;

public class JetPlane extends Aircraft {
	public JetPlane(long p_id, String p_name, Coordinates p_coordinate) {
		super(p_id, p_name, p_coordinate);
	}

	@Override
	public void updateConditions() {
		String weather = this.weatherTower.getWeather(this.coordinates);
		try {
			switch (weather) {
				case "SUN":
					printLog("Praise the Sun!");
					this.coordinates.setLatitude(10);
					this.coordinates.setHeight(2);
					break;

				case "RAIN":
					printLog("It's raining. Better watch out for lightings.");
					this.coordinates.setLatitude(5);
					break;

				case "FOG":
					printLog("We must traverse the fog.");
					this.coordinates.setLatitude(1);
					break;

				case "SNOW":
					printLog("OMG! Winter is coming!");
					this.coordinates.setHeight(-7);
					break;
				
				default:
					throw new RuntimeException("Unknown weather condition: " + weather);
			}
		} catch (HeightTooLowException e) {
			printLanding();
			this.weatherTower.unregister(this);
		}
	}
}
