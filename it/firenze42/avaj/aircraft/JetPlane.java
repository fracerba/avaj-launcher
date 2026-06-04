package it.firenze42.avaj.aircraft;

// class JetPlane
// {
// +JetPlane(long p_id, string p_name, Coordinates p_coordinate)
// +void updateConditions()
// }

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
					this.coordinates.setLatitude(10);
					this.coordinates.setHeight(2);
					printLog("Praise the Sun!");
					break;

				case "RAIN":
					this.coordinates.setLatitude(5);
					printLog("It's raining. Better watch out for lightings.");
					break;

				case "FOG":
					this.coordinates.setLatitude(1);
					printLog("We must traverse the fog.");
					break;

				case "SNOW":
					this.coordinates.setHeight(-7);
					printLog("OMG! Winter is coming!");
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
