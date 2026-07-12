package edu.epicode.magazzino.model.mutlithreading;

import edu.epicode.magazzino.WarehouseService;
import edu.epicode.magazzino.model.Product;
import edu.epicode.magazzino.model.strategy.UnderStockSearchStrategy;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * Runs on its own periodically
 * checks low stocks and do not block the CLI
 * Safely reads the product tree in concurrence
 */
public class InventoryMonitor {
        private static final Logger LOGGER = Logger.getLogger(InventoryMonitor.class.getName());
        private final WarehouseService service;
        private final int minimumStock;
        private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        public InventoryMonitor(WarehouseService service, int minimumStock) {
            this.service = service;
            this.minimumStock = minimumStock;
        }

        public void start(long intervalSeconds) {
            scheduler.scheduleAtFixedRate(this::checkStocks, intervalSeconds, intervalSeconds, TimeUnit.SECONDS);
        }

        private void checkStocks() {
            List<Product> underMinimumStock = service.search(new UnderStockSearchStrategy(minimumStock));
            if (!underMinimumStock.isEmpty()) {
                String productNames = underMinimumStock.stream().map(Product::getName).collect(Collectors.joining(", "));
                LOGGER.log(Level.WARNING, underMinimumStock.size() + " the automatic monitor has found under minimum stock products");
                System.out.println("\n⚠ [MONITOR] " + underMinimumStock.size()
                        + " products under minimum stock (of " + minimumStock + "): " + productNames);
            }
        }

        public void stop() { scheduler.shutdown(); }
    }