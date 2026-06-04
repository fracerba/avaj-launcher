package it.firenze42.avaj.exceptions;

public class InvalidAircraftTypeException extends RuntimeException {
    public InvalidAircraftTypeException(String type) {
        super("Invalid aircraft type: \"" + type + "\"");
    }
}
