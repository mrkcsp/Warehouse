package edu.epicode.magazzino.model;

import edu.epicode.magazzino.model.iterator.ProductIterator;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Composite node, holds other StoredUnits (sub-categories or products)
 * units is a CopyOnWriteArrayList because InventoryMonitor
 * reads it from a background thread
 */
public class Category implements StoredUnit, Iterable<Product> {

    private String name;

    //Composite pattern per calcolare le unità totali nel magazzino

    //array sincronizzato per la concurrency del multithreading
    private List<StoredUnit> units = new CopyOnWriteArrayList<>();

    public Category(String name){
        this.name = name;
    }

    public void addUnit(StoredUnit unit){
        units.add(unit);
    }

    public void removeUnit(StoredUnit unit){
        units.remove(unit);
    }

    public String getName() {
        return name;
    }

    @Override
    public void showDetails(){
        System.out.println("Category -> " + name);
        for (StoredUnit unit : units){
            unit.showDetails();
        }
    }

    @Override
    public int getTotalQuantity(){
        // :: method reference (prendi unit che passa e premi getTotalQuantity()
        return units.stream().mapToInt(StoredUnit::getTotalQuantity).sum();
    }

    @Override
    public double getTotalCost(){
        return units.stream().mapToDouble(StoredUnit::getTotalCost).sum();
    }

    @Override
    public String toString(){
        return name;
    }

    @Override
    public void collectProducts(List<Product> accumulator){
        for(StoredUnit unit : this.units){
            unit.collectProducts(accumulator);
        }
    }

    public List<Product> getAllProducts(){
        List<Product> accumulator = new ArrayList<>();
        collectProducts(accumulator);
        return Collections.unmodifiableList(accumulator);
    }

    public List<Category> getAllCategories(){
        List<Category> accumulator = new ArrayList<>();
        accumulator.add(this);
        units.stream()
                .filter(Category.class::isInstance)
                .map(Category.class::cast)
                .forEach(cat -> accumulator.addAll(cat.getAllCategories()));

        return Collections.unmodifiableList(accumulator);
    }

    @Override
    public Iterator<Product> iterator() {
        return new ProductIterator(getAllProducts());
    }

    /**
     * Removes the target product from the tree
     *
     * @return true if the product was found and removed
     */
    public boolean removeProductRecursive(Product target) {
        if (units.remove(target)) return true;
        for (StoredUnit unit : units) {
            if (unit instanceof Category cat && cat.removeProductRecursive(target)) {
                return true;
            }
        }
        return false;
    }
}


