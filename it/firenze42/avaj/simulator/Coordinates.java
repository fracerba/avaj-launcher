package it.firenze42.avaj.simulator;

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
		if (newLongitude < 0) {
			this.longitude = 0;
			// throw new InvalidLongitudeException("Longitude cannot be less than 0.");
		}
		else if (this.longitude > Integer.MAX_VALUE) {
			this.longitude = Integer.MAX_VALUE;
			// throw new InvalidLongitudeException("Longitude cannot be less than 0.");
		}
		this.longitude = (int) newLongitude;
	}

	public void setLatitude(int latitude) {
		long newLatitude = this.latitude + latitude;
		if (this.latitude < 0) {
			this.latitude = 0;
			// throw new InvalidLatitudeException("Latitude cannot be less than 0.");
		}
		else if (newLatitude > Integer.MAX_VALUE) {
			this.latitude = Integer.MAX_VALUE;
			// throw new InvalidLatitudeException("Latitude cannot be less than 0.");
		}
		this.latitude = (int) newLatitude;
	}

	public void setHeight(int height) {
		this.height += height;
		if (this.height > 100) {
			this.height = 100;
			// throw new HeightTooHighException("Height cannot be greater than 100.");
		}
		else if (this.height < 0) {
			this.height = 0;
			// throw new HeightTooLowException("Height cannot be less than 0.");
		}
	}
}
