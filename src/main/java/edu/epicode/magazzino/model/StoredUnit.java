package edu.epicode.magazzino.model;

import java.util.List;

/**
 * Composite component: implemented by both the composite (category)
 * and the leaf (product)
 */
public interface StoredUnit {
    void showDetails();

    int getTotalQuantity();

    double getTotalCost();

    void collectProducts(List<Product> accumulator);
}
