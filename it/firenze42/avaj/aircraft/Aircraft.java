package it.firenze42.avaj.aircraft;

import it.firenze42.avaj.simulator.Coordinates;
import it.firenze42.avaj.weather.Logger;

public class Aircraft extends Flyable{
	protected long id;
	protected String name;
	protected Coordinates coordinates;

	protected Aircraft(long p_id, String p_name, Coordinates p_coordinate) {
		this.id = p_id;
		this.name = p_name;
		this.coordinates = p_coordinate;
	}

	public void updateConditions() {}

	public String getInfo() {
		return this.getClass().getSimpleName() + "#" + this.name + "(" + this.id + ")";
	}

	protected void printLog(String message) {	
		Logger.getLogger().printMessage(this.getInfo() + ": " + message);
	}

	protected void landingProcedure() {
		Logger.getLogger().printMessage(this.getInfo() + " landing.");
		this.weatherTower.unregister(this);
	}
}
