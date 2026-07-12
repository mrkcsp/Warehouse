package edu.epicode.magazzino.model.strategy;

import edu.epicode.magazzino.model.Product;

import java.util.List;
import java.util.stream.Collectors;

public class SearchByNameStrategy implements ProductSearchStrategy {

    String name;

    /** Case-insensitive match on product name. */
    public SearchByNameStrategy(String name){
        this.name = name;
    }

    @Override
    public List<Product> filtered(List<Product> inventoryList){
        List<Product> newinventoryList = inventoryList.stream()
                        .filter(product -> product.getName().toLowerCase().contains(name.toLowerCase()))
                        .collect(Collectors.toList());
        return newinventoryList;
    }
}
