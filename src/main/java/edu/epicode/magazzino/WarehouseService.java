package edu.epicode.magazzino;

import edu.epicode.magazzino.model.Category;
import edu.epicode.magazzino.model.Product;
import edu.epicode.magazzino.model.StoredUnit;
import edu.epicode.magazzino.model.javaIO.InventoryWriter;
import edu.epicode.magazzino.model.registry.Registry;
import edu.epicode.magazzino.model.strategy.ProductSearchStrategy;
import edu.epicode.magazzino.model.strategy.SearchByNameStrategy;

import java.util.List;


public class WarehouseService {

    private final Category root;
    private final Registry<Category> categoryRegistry = new Registry<>();

    /**
     * @param root the warehouse root category, indexed in the internal
     *             registry so it's findable by name (warehouse)
     */
    public WarehouseService(Category root){
        this.root = root;
        this.categoryRegistry.register(root.getName(), root);
    }

    public void addCategory(String nome){
        Category category = new Category(nome);
        root.addUnit(category);
        //O(1)
        categoryRegistry.register(nome, category);
    }

    public void addProduct(String name, double cost, int quantity, Category category){

        StoredUnit product = new Product.ProductBuilder(name, cost)
                .setQuantity(quantity)
                .build();

        category.addUnit(product);
    }

    /** @return true if the product was found anywhere in the tree and removed */
    public boolean removeProduct(Product product){
        return root.removeProductRecursive(product);
    }

    public int totalQuantity(){
        return root.getTotalQuantity();
    }

    public void getProducts(){
        root.showDetails();
    }


    public Category searchForCategory(String name){
        //from O(n) to O(1)
        //does toLowerCase inside
        return categoryRegistry.find(name).orElse(null);
    }

    public List<Product> search(ProductSearchStrategy strategy){
        return strategy.filtered(root.getAllProducts());
    }

    /** Convenience wrapper of search for common by-name case. */
    public List<Product> searchForName(String name){
        return search(new SearchByNameStrategy(name));
    }

    public void exportInventory(String path){
        InventoryWriter.writeFile(root, path);
    }
}


