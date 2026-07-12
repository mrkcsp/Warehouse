package edu.epicode.magazzino.model.factory;

import edu.epicode.magazzino.model.Product;

public class Unload extends Movement {


    public Unload(Product product, int quantity, String destination) {
        super(product, quantity, destination);
    }

    @Override
    public int newStock(int actualStock){
        return actualStock - this.quantity;
    }
}
