package it.firenze42.avaj.simulator;

import it.firenze42.avaj.exceptions.InvalidLongitudeException;
import it.firenze42.avaj.exceptions.InvalidLatitudeException;
import it.firenze42.avaj.exceptions.HeightTooHighException;
import it.firenze42.avaj.exceptions.HeightTooLowException;

// class Coordinates
// {
// -int longitude
// -int latitude
// -int height
// ~Coordinates(int p_longitude, int p_latitude, int p_height)
// +int getLongitude()
// +int getLatitude()
// +int getHeight()
// }

public class Coordinates {
	private int longitude;
	private int latitude;
	private int height;

	Coordinates(int p_longitude, int p_latitude, int p_height) {
		if (p_longitude < 0)
			throw new InvalidLongitudeException();
		if (p_latitude < 0)
			throw new InvalidLatitudeException();
		if (p_height < 0)
			throw new HeightTooLowException();
		if (p_height > 100)
			throw new HeightTooHighException();

		this.longitude = p_longitude;
		this.latitude = p_latitude;
		this.height = p_height;
	}

	public int getLongitude() {
		return this.longitude;
	}

	public int getLatitude() {
		return this.latitude;
	}

	public int getHeight() {
		return this.height;
	}

	public void setLongitude(int longitude) {
		long newLongitude = this.longitude + longitude;
		if (newLongitude < 0)
			this.longitude = 0;
		else if (newLongitude > Integer.MAX_VALUE)
			this.longitude = Integer.MAX_VALUE;
		else
			this.longitude = (int) newLongitude;
	}

	public void setLatitude(int latitude) {
		long newLatitude = this.latitude + latitude;
		if (newLatitude < 0)
			this.latitude = 0;
		else if (newLatitude > Integer.MAX_VALUE)
			this.latitude = Integer.MAX_VALUE;
		else
			this.latitude = (int) newLatitude;
	}

	public void setHeight(int height) {
		this.height += height;
		if (this.height > 100)
			this.height = 100;
		else if (this.height < 0) {
			this.height = 0;
			throw new HeightTooLowException();
		}
	}
}
