package it.firenze42.avaj.exceptions;

public class InvalidLongitudeException extends RuntimeException {
    public InvalidLongitudeException() {
        super("Longitude cannot be less than 0.");
    }
}
