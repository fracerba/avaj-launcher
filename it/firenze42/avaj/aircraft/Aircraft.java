package it.firenze42.avaj.aircraft;

// class Aircraft
// {
// #long id
// #string name
// #Coordinates coordinates
// #Aircraft(long p_id, string p_name, Coordinates p_coordinate)
// }

import it.firenze42.avaj.simulator.Coordinates;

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

	public String getName() {
		return this.getClass().getSimpleName() + "#" + this.name + "(" + this.id + ")";
	}

	protected void printLog(String message) {	
		this.weatherTower.printMessage(this.getName() + ": " + message);
	}

	protected void printLanding() {
		this.weatherTower.printMessage(this.getName() + " landing.");
	}
}
