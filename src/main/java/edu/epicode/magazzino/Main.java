package edu.epicode.magazzino;

import edu.epicode.magazzino.model.Category;
import edu.epicode.magazzino.model.MovementService;
import edu.epicode.magazzino.model.javaIO.InventoryReader;
import edu.epicode.magazzino.model.logger.LogConfig;
import edu.epicode.magazzino.model.mutlithreading.InventoryMonitor;

/**
 * Composition root that starts services, reloads any existing inventory snapshot,
 * starts the background monitor and run the CLI until exit
 */
public class Main {
    public static void main(String[] args){

        LogConfig.setup();
        Category root = new Category("Warehouse");
        WarehouseService service = new WarehouseService(root);
        InventoryReader.loadFile(service, "./inventory.csv");
        InventoryMonitor monitor = new InventoryMonitor(service, 10);
        MovementService movementService = new MovementService();
        WarehouseCLI cli = new WarehouseCLI(service, movementService);
        monitor.start(30);
        cli.start();
        monitor.stop();

    }
}
