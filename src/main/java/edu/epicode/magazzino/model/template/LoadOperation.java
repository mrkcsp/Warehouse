package edu.epicode.magazzino.model.template;

import edu.epicode.magazzino.WarehouseService;
import edu.epicode.magazzino.model.MovementService;
import edu.epicode.magazzino.model.Product;

import java.util.Scanner;

/** Template Method hook for the Load flow. */
public class LoadOperation extends MovementOperation{
    public LoadOperation(WarehouseService service, MovementService movementService, Scanner input){
        super(service, movementService, input);
    }

    @Override
    protected String getLabel() {
        return "LOAD";
    }
    protected String getSearchVerb(){
        return "load";
    }
    protected String getQuantityVerb(){
        return "to load";
    }
    protected String getPassedVerb(){
        return "loaded";
    }
    protected void applyMovement(Product product, int quantity){
        movementService.load(product, quantity, "Warehouse");
    }
}
