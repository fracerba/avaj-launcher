package it.firenze42.avaj.exceptions;

public class HeightTooLowException extends RuntimeException {
    public HeightTooLowException() {
        super("Height cannot be less than 0.");
    }
}
