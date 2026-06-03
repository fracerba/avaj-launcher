package it.firenze42.avaj.aircraft;

// class Balloon
// {
// +Balloon(long p_id, string p_name, Coordinates p_coordinate)
// +void updateConditions()
// }

import it.firenze42.avaj.simulator.Coordinates;

public class Balloon extends Aircraft {
	public Balloon(long p_id, String p_name, Coordinates p_coordinate) {
		super(p_id, p_name, p_coordinate);
	}

	@Override
	public void updateConditions() {
		//to-do
	}
}

