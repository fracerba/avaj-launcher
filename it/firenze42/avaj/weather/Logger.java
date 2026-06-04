package it.firenze42.avaj.weather;

import java.io.FileWriter;
import java.io.IOException;

public class Logger {
	private static Logger Logger = null;
	private FileWriter writer;

	private Logger(FileWriter writer) {
		this.writer = writer;
	}

	public static Logger getLogger(FileWriter writer) {
		if (Logger == null) {
			Logger = new Logger(writer);
		}
		return Logger;
	}

	public void printMessage(String message) {
		try {
			writer.write(message + "\n");
		} catch (IOException e) {
			System.out.println("Error writing to file: " + e.getMessage());
			e.printStackTrace();
		}
	}

	public void close() {
		try {
			writer.close();
		} catch (IOException e) {
			System.out.println("Error closing file: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
