package edu.epicode.magazzino.model.javaIO;

import edu.epicode.magazzino.model.Category;
import edu.epicode.magazzino.model.Product;
import edu.epicode.magazzino.model.exception.ExportException;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Writes the warehouse snapshot to a CSV
 */
public class InventoryWriter {
    public static void writeFile(Category root, String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write("category;name;cost;quantity");
            writer.newLine();
            for (Category category : root.getAllCategories()) {
                if (category == root) continue;
                for (Product p : category.getAllProducts()) {
                    String cost = Double.toString(p.getCost());
                    writer.write(category.getName() + ";" + p.getName() + ";" + cost.replace(".", ",") + ";" + p.getQuantity());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            Logger.getLogger(InventoryWriter.class.getName())
                    .log(Level.SEVERE, "Error during the inventory export", e);
            throw new ExportException("Impossible to export the inventory", e);
        }
    }
}