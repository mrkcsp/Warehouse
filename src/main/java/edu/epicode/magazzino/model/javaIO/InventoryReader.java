package edu.epicode.magazzino.model.javaIO;

import edu.epicode.magazzino.WarehouseService;
import edu.epicode.magazzino.model.Category;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Reads and loads the warehouse snapshot from a CSV,
 * if missing start the inventory at zero
 */
public class InventoryReader {
    private static final Logger LOGGER = Logger.getLogger(InventoryReader.class.getName());

    public static void loadFile(WarehouseService service, String path) {
        File file = new File(path);
        if (!file.exists()) {
            System.out.println("No file found at (" + path + "): the warehouse starts empty");
            return;
        }

        int loadedLines = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            //skips over the titles
            reader.readLine();
            String riga;
            while ((riga = reader.readLine()) != null) {
                if (loadLine(service, riga)) {
                    loadedLines++;
                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.WARNING, "Impossible to load the data from the file at " + path, e);
            System.out.println("Impossible to read the data from the file: the warehouse starts empty");
            return;
        }

        if (loadedLines == 0) {
            System.out.println("The file at (" + path + ") is empty or does not contain valid data: the warehouse starts empty");
        } else {
            System.out.println("Loaded " + loadedLines + " products from " + path);
        }
    }

    private static boolean loadLine(WarehouseService service, String line) {
        try {
            if (line.isBlank()) return false;
            String[] fields = line.split(";");
            String categoryName = fields[0].trim();
            String name = fields[1].trim();
            double cost = Double.parseDouble(fields[2].trim().replace(",", "."));
            int quantity = Integer.parseInt(fields[3].trim());

            Category category = service.searchForCategory(categoryName);
            if (category == null) {
                service.addCategory(categoryName);
                category = service.searchForCategory(categoryName);
            }
            service.addProduct(name, cost, quantity, category);
            return true;
        } catch (RuntimeException e) {
            LOGGER.log(Level.WARNING, "line not valid in the seed file, skipped: " + line, e);
            return false;
        }
    }
}