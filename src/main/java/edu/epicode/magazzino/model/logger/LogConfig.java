package edu.epicode.magazzino.model.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * directs every logger through the fileHandler everywhere in the project just logs
 *  without configuring new handlers
 */
public class LogConfig {

    public static void setup() {
        Logger root = Logger.getLogger("");

        for (Handler handler : root.getHandlers()) {
            root.removeHandler(handler);
        }

        try {
            FileHandler fileHandler = new FileHandler("logs.txt", true); // append = true
            fileHandler.setFormatter(new SimpleFormatter());
            fileHandler.setLevel(Level.WARNING);
            root.addHandler(fileHandler);
            root.setLevel(Level.WARNING);
        } catch (IOException e) {
            System.err.println("Log on the file is not available: " + e.getMessage());
        }
    }
}