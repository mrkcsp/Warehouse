package edu.epicode.magazzino.model.factory;

import edu.epicode.magazzino.model.Product;

/**
 * Factory creates the concrete
 */
public class MovementFactory {

    public enum MovementType {
        LOAD,
        UNLOAD
    }

    /**
     * @throws IllegalArgumentException if type is not a known one
     */
    public static Movement create(Product product, int quantity, String destination, MovementType type) {
        switch (type){
            case LOAD:
                return new Load(product, quantity, destination);

            case UNLOAD:
                return new Unload(product, quantity, destination);

            default:
                throw new IllegalArgumentException("Does not exists a movement of this type");
        }
    }
}
