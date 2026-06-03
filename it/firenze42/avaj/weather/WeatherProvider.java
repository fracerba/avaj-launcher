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
		//to-do
		return "";
	}
}
