package edu.epicode.magazzino.model;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Shared console interaction, used by both (Load/Unload) * and the remove product
 */
public class ProductSelector {
    private static final Logger LOGGER = Logger.getLogger(ProductSelector.class.getName());

    public static Product select(List<Product> results, Scanner input) {
        if (results.isEmpty()) {
            System.out.println("No elements found");
            return null;
        }
        if (results.size() == 1) {
            return results.get(0);
        }
        System.out.println("Results are:");
        for (int i = 0; i < results.size(); i++) {
            System.out.println(i + ". " + results.get(i).getName());
        }
        System.out.println("Select one of these:");
        try {
            int choice = input.nextInt();
            input.nextLine();
            if (choice >= results.size() || choice < 0) {
                throw new ArrayIndexOutOfBoundsException("Choice cannot be minor of zero or superior to the provided list dimension");
            }
            return results.get(choice);
        } catch (ArrayIndexOutOfBoundsException e) {
            LOGGER.log(Level.WARNING, "Invalid index", e);
            System.out.println(e.getMessage());
            return null;
        }
    }
}
