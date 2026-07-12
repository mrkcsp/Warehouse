package edu.epicode.magazzino.model.strategy;

import edu.epicode.magazzino.model.Product;

import java.util.List;
import java.util.stream.Collectors;

public class UnderStockSearchStrategy implements ProductSearchStrategy{
    private int value;

    /** Matches the products in which quantity is below the base value */
    public UnderStockSearchStrategy(int value){
        this.value = value;
    }

    @Override
    public List<Product> filtered(List<Product> inventoryList){
        List<Product> newinventoryList = inventoryList.stream()
                .filter(product -> product.getQuantity() < value)
                .collect(Collectors.toList());
        return newinventoryList;
    }
}
