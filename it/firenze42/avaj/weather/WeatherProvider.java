package it.firenze42.avaj.weather;

import it.firenze42.avaj.simulator.Coordinates;

// class WeatherProvider <<Singleton>>
// {
// -string[] weather
// -WeatherProvider()
// +string getCurrentWeather(Coordinates p_coordinates)
// }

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
		long seed = (p_coordinates.getLongitude() * p_coordinates.getLatitude()) + p_coordinates.getHeight();
		return weather[(int) ((Math.abs(seed) % 4))];
	}
}
