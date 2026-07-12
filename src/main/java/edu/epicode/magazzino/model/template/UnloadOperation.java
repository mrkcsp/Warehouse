package edu.epicode.magazzino.model.template;

import edu.epicode.magazzino.WarehouseService;
import edu.epicode.magazzino.model.MovementService;
import edu.epicode.magazzino.model.Product;

import java.util.Scanner;

/** Template Method hook for the Unload flow. */
public class UnloadOperation extends MovementOperation{
    public UnloadOperation(WarehouseService service, MovementService movementService, Scanner input){
        super(service, movementService, input);
    }

    @Override
    protected String getLabel() {
        return "UNLOAD";
    }
    protected String getSearchVerb(){
        return "unload";
    }
    protected String getQuantityVerb(){
        return "remove";
    }
    protected String getPassedVerb(){
        return "removed";
    }
    protected void applyMovement(Product product, int quantity){
        movementService.unload(product, quantity, "Warehouse");
    }
}
