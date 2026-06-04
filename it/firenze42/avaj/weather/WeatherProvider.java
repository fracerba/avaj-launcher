package it.firenze42.avaj.weather;

import it.firenze42.avaj.simulator.Coordinates;

public class WeatherProvider {
	private String[] weather = {"RAIN", "FOG", "SUN", "SNOW"};
	private static WeatherProvider weatherProvider = null;

	private WeatherProvider() {}

	public static WeatherProvider getProvider() {
		if (weatherProvider == null) {
			weatherProvider = new WeatherProvider();
		}
		return weatherProvider;
	}

	public String getCurrentWeather(Coordinates p_coordinates) {
		long seed = (p_coordinates.getLongitude() * 17) ^ (p_coordinates.getLatitude() * 13) ^ (p_coordinates.getHeight() * 7);
		return weather[(int) ((Math.abs(seed) % 100) / 25)];
	}
}
