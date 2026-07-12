package edu.epicode.magazzino.model;

import java.util.List;

/**
 * Composite leaf
 * quantity can be only inserted at creation or changed via
 * the package-private updateStock
 * no outside call can be made
 */
public class Product implements StoredUnit{
    private String name;
    private double cost;
    private int quantity;

    private Product(ProductBuilder builder) {
        this.name = builder.name;
        this.quantity = builder.quantity;
        this.cost = builder.cost;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getCost() {
        return cost;
    }

    //package-private
    void updateStock(int newQuantity){
        this.quantity = newQuantity;
    }

    @Override
    public void showDetails(){
        System.out.println("    Product details -> " + this.name + " - " + this.quantity + " units");
    }

    @Override
    public int getTotalQuantity(){
        return this.quantity;
    }

    @Override
    public double getTotalCost(){
        return this.cost * quantity;
    }

    @Override
    public void collectProducts(List<Product> accumulator){
        accumulator.add(this);
    }

    @Override
    public String toString(){
        return name + " - " + quantity;
    }

    /**
     * quantity defaults to 0 and is optional, name/cost
     * are required
     */
    public static class ProductBuilder {
        private String name;
        private int quantity = 0;
        private double cost;

        public ProductBuilder(String name, double cost){
            this.name = name;
            this.cost = cost;
        }

        public ProductBuilder setQuantity(int quantity){
            this.quantity = quantity;
            return this;
        }

        public Product build(){
            return new Product(this);
        }
    }
}
