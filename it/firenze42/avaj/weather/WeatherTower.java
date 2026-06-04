package it.firenze42.avaj.weather;

// class WeatherTower
// {
// +string getWeather(Coordinates p_coordinates)
// +void changeWeather()
// }

import it.firenze42.avaj.simulator.Coordinates;

public class WeatherTower extends Tower {
	private static WeatherProvider provider = WeatherProvider.getProvider();

	public String getWeather(Coordinates p_coordinates) {
		return provider.getCurrentWeather(p_coordinates);
	}

	public void changeWeather() {
		this.conditionChanged();
	}
}
