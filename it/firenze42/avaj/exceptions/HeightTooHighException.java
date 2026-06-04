package it.firenze42.avaj.exceptions;

public class HeightTooHighException extends RuntimeException {
    public HeightTooHighException() {
        super("Height cannot be greater than 100.");
    }
}
