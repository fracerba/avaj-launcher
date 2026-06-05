package it.firenze42.avaj.weather;

import java.io.FileWriter;
import java.io.IOException;

public class Logger {
	private static Logger logger = null;
	private FileWriter writer = null;

	private Logger() {}

	public static Logger getLogger() {
		if (logger == null) {
			logger = new Logger();
		}
		return logger;
	}

	public void init(FileWriter writer) {
		if (writer == null) {
			System.out.println("FileWriter cannot be null.");
			return;
		}
		this.writer = writer;
	}

	public void printMessage(String message) {
		if (writer == null) {
			System.out.println("Logger not initialized with a FileWriter.");
			return;
		}
		try {
			writer.write(message + "\n");
		} catch (IOException e) {
			System.out.println("Error writing to file: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
