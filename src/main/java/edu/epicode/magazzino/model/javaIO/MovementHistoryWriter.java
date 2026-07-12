package edu.epicode.magazzino.model.javaIO;

import edu.epicode.magazzino.model.exception.ExportException;
import edu.epicode.magazzino.model.factory.Movement;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Writes the confirmed movements of the session to a CSV
 */
public class MovementHistoryWriter {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public static void write(List<Movement> hystory, String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write("date;type;product;quantity;destination");
            writer.newLine();
            for (Movement movement : hystory) {
                writer.write(movement.getDate().format(DATE_FORMAT) + ";"
                        + movement.getClass().getSimpleName() + ";"
                        + movement.getProduct().getName() + ";"
                        + movement.getQuantity() + ";"
                        + movement.getDestination());
                writer.newLine();
            }
        } catch (IOException e) {
            Logger.getLogger(MovementHistoryWriter.class.getName())
                    .log(Level.SEVERE, "Error during export of movement hystory", e);
            throw new ExportException("Impossible to export the movement hystory", e);
        }
    }
}