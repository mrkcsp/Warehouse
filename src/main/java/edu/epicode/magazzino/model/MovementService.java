package edu.epicode.magazzino.model;

import edu.epicode.magazzino.model.exception.InsufficientStockException;
import edu.epicode.magazzino.model.factory.MovementFactory;
import edu.epicode.magazzino.model.factory.Movement;
import edu.epicode.magazzino.model.javaIO.MovementHistoryWriter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Applies movemets to product and keeps the history,
 * so stock updates and the movement log go through here
 */
public class MovementService {

    private final List<Movement> history = new ArrayList<>();

    public void load(Product product, int quantity, String destination){
        this.updateStock(MovementFactory.create(product,quantity, destination, MovementFactory.MovementType.LOAD));
    }

    public void unload(Product product, int quantity, String destination){
        this.updateStock(MovementFactory.create(product,quantity, destination, MovementFactory.MovementType.UNLOAD));
    }

    /**
     * Validates and applies a movement, records it in the history
     * if rejected does not appear in the log
     *
     * @throws InsufficientStockException if the movement would try to move stock below zero
     */
    public void updateStock(Movement movement){
        Product product = movement.getProduct();
        int productQuantity = product.getTotalQuantity();
        int newStock = movement.newStock(productQuantity);

        if(newStock < 0){
            throw new InsufficientStockException("Insufficient disponible quantity");
        }
        
        product.updateStock(newStock);
        history.add(movement);
    }

    public List<Movement> getHistory(){
        return Collections.unmodifiableList(history);
    }

    public void exportHistory(String path){
        MovementHistoryWriter.write(history, path);
    }
}
