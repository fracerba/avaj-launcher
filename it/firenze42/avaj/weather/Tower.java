package it.firenze42.avaj.weather;

import java.util.List;
import it.firenze42.avaj.aircraft.Flyable;

public class Tower {
	private List<Flyable> observers = new java.util.ArrayList<>();

	public void register(Flyable p_flyable) {
		String info = p_flyable.getInfo();
		Logger.getLogger().printMessage("Tower says: " + info + " registered to weather tower.");
		this.observers.add(p_flyable);
	}

	public void unregister(Flyable p_flyable) {
		String info = p_flyable.getInfo();
		Logger.getLogger().printMessage("Tower says: " + info + " unregistered from weather tower.");
		this.observers.remove(p_flyable);
	}

	protected void conditionChanged() {
		for (Flyable flyable : new java.util.ArrayList<>(observers))
			flyable.updateConditions();
	}

	public int getFlyableCount() {
		return observers.size();
	}
}
