package it.firenze42.avaj.weather;

import java.util.List;
import it.firenze42.avaj.aircraft.Flyable;

// class Tower
// {
// - List<Flyable*> observers
// +void register(Flyable* p_flyable)
// +void unregister(Flyable* p_flyable)
// #void conditionChanged()
// }

public class Tower {
	private List<Flyable> observers;

	public void register(Flyable p_flyable) {
		this.observers.add(p_flyable);
	}

	public void unregister(Flyable p_flyable) {
		this.observers.remove(p_flyable);
	}

	protected void conditionChanged() {
		// to-do:
	}
}
