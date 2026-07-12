package edu.epicode.magazzino.model.factory;

import edu.epicode.magazzino.model.Product;

public class Load extends Movement {

    public Load(Product product, int quantity, String destination) {
        super(product, quantity, destination);
    }

    @Override
    public int newStock(int actualStock){
        return actualStock + this.quantity;
    }
}
