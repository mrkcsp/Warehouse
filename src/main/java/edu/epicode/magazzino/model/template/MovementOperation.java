package edu.epicode.magazzino.model.template;

import edu.epicode.magazzino.WarehouseService;
import edu.epicode.magazzino.model.MovementService;
import edu.epicode.magazzino.model.Product;
import edu.epicode.magazzino.model.ProductSelector;

import java.util.List;
import java.util.Scanner;

public abstract class MovementOperation {

    //minimum  visibility possible
    protected final WarehouseService service;
    protected final MovementService movementService;
    protected final Scanner input;

    /**
     * Template Method, exec is a fixed skeleton shared by Load and
     * Unload
     */
    protected MovementOperation(WarehouseService service, MovementService movementService, Scanner input){
        this.service = service;
        this.movementService = movementService;
        this.input = input;
    }

    public final void exec(){
        System.out.println(getLabel());
        System.out.println("Search the product " + getSearchVerb() + ": ");
        String searchedName = input.nextLine();

        List<Product> results = service.searchForName(searchedName);
        if (results.isEmpty()){
            System.out.println("No elements found");
            return;
        }

        Product selectedProduct = ProductSelector.select(results, input);
        if (selectedProduct == null) {
            return;
        }

        System.out.println("Selected\n" + selectedProduct.getName() + " - " + selectedProduct.getQuantity() + " units in the warehouse");
        System.out.println("Indicate the quantity " + getQuantityVerb() + ": ");
        int quantity = input.nextInt();
        input.nextLine();

        applyMovement(selectedProduct, quantity);

        System.out.println("Quantity " + getPassedVerb() + " correctly");
        System.out.println("The new stock availability is:\n"
                + selectedProduct.getName()
                + " - "
                + selectedProduct.getQuantity()
                + " units in the warehouse");
    }



    protected abstract String getLabel();
    protected abstract String getSearchVerb();
    protected abstract String getQuantityVerb();
    protected abstract String getPassedVerb();
    protected abstract void applyMovement(Product product, int quantity);

}
