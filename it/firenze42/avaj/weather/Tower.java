package it.firenze42.avaj.weather;

import java.util.List;
import java.io.FileWriter;
import it.firenze42.avaj.aircraft.Flyable;

// class Tower
// {
// - List<Flyable*> observers
// +void register(Flyable* p_flyable)
// +void unregister(Flyable* p_flyable)
// #void conditionChanged()
// }

public class Tower {
	private List<Flyable> observers = new java.util.ArrayList<>();
	private Logger logger = null;

	public void register(Flyable p_flyable) {
		printMessage("Tower says: " + p_flyable.getName() + " registered to weather tower.");
		this.observers.add(p_flyable);
	}

	public void unregister(Flyable p_flyable) {
		printMessage("Tower says: " + p_flyable.getName() + " unregistered from weather tower.");
		this.observers.remove(p_flyable);
	}

	protected void conditionChanged() {
		for (Flyable flyable : new java.util.ArrayList<>(observers)) {
			flyable.updateConditions();
		}
	}

	public void setLogger(FileWriter writer) {
		this.logger = Logger.getLogger(writer);
	}

	public void printMessage(String message) {
		this.logger.printMessage(message);
	}

	public void closeLogger() {
		this.logger.close();
	}
}
