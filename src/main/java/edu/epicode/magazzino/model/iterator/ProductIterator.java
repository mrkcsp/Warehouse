package edu.epicode.magazzino.model.iterator;


import edu.epicode.magazzino.model.Product;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Iterator pattern has a traversal over a flattened product list
 */
public class ProductIterator implements Iterator<Product> {

    private List<Product> productList;
    private int currentIndex = 0;

    public ProductIterator(List<Product> accumulator) {
        this.productList = accumulator;
    }


    @Override
    public boolean hasNext(){
        return this.currentIndex < this.productList.size();
    }

    @Override
    public Product next(){
        if (!this.hasNext()){
            throw new NoSuchElementException("No more elements in the list");
        }
        return this.productList.get(currentIndex++);
    }
}

