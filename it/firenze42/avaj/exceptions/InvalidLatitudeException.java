package it.firenze42.avaj.exceptions;

public class InvalidLatitudeException extends RuntimeException {
    public InvalidLatitudeException() {
        super("Latitude must be a positive number.");
    }
}
