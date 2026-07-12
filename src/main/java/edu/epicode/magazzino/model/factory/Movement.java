package edu.epicode.magazzino.model.factory;

import edu.epicode.magazzino.model.Product;

import java.time.LocalDateTime;

/**
 * Base type for a stock movement
 * Part of the Factory pattern, the movementFactory decides which concrete
 */
public abstract class Movement {
    Product product;
    int quantity;
    LocalDateTime date = LocalDateTime.now();
    String destination;

    public Movement(Product product, int quantity, String destination) {
        this.product = product;
        this.quantity = quantity;
        this.destination = destination;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getDestination() {
        return destination;
    }

    /**
     * Computes the stock quantity
     * @param actualStock the product current quantity
     * @return the quantity after a movement is applied
     */
    public abstract int newStock(int actualStock);

}
