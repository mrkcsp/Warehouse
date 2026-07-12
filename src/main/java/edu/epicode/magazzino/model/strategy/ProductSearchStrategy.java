package edu.epicode.magazzino.model.strategy;

import edu.epicode.magazzino.model.Product;

import java.util.List;

/**
 * Strategy pattern has a filter over the product list,
 * chose at runtime
 */
public interface ProductSearchStrategy {
    List<Product> filtered(List<Product> inventoryList);
}
