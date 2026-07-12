package edu.epicode.magazzino;

import edu.epicode.magazzino.model.Category;
import edu.epicode.magazzino.model.MovementService;
import edu.epicode.magazzino.model.Product;
import edu.epicode.magazzino.model.ProductSelector;
import edu.epicode.magazzino.model.exception.FunctionNotImplementedYetException;
import edu.epicode.magazzino.model.exception.InsufficientStockException;
import edu.epicode.magazzino.model.strategy.UnderStockSearchStrategy;
import edu.epicode.magazzino.model.template.LoadOperation;
import edu.epicode.magazzino.model.template.UnloadOperation;


import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * The interactive menu loop
 * delegate real operation to services
 */
public class WarehouseCLI {
    private static final Logger LOGGER = Logger.getLogger(WarehouseCLI.class.getName());

    private final WarehouseService service;
    private final MovementService movementService;


    public WarehouseCLI(WarehouseService service, MovementService movementService){
        this.service = service;
        this.movementService = movementService;
    }

    public void start(){

        Scanner input = new Scanner(System.in);
        String command;
        String choice;

        while (true) {

            this.principalMenu();

            if (!input.hasNextLine()) {
                break;
            }

            try{
                command = input.nextLine();
                System.out.println("#####################\n");
                System.out.println("Selected " + command);

                if (command.equals("0")) break;

                switch(command){
                    case "1":
                        System.out.println("Category and product list:");
                        service.getProducts();
                        break;
                    case "2":
                        do {

                            this.menuInserimento();

                            choice = input.nextLine();

                            switch (choice) {
                                case "1":
                                    String name = ask("Provide a name for the category", input);
                                    if (name.isEmpty()) {
                                        System.out.println("The name cannot be empty");
                                        break;
                                    }
                                    if (service.searchForCategory(name) != null) {
                                        System.out.println("A category with this name already exist in the system!");
                                        break;
                                    }
                                    service.addCategory(name);
                                    System.out.println("Category added.");
                                    break;

                                case "2":
                                    String categoryName = ask("Provide the name of the category where put the product", input);

                                    Category cat = service.searchForCategory(categoryName);
                                    if (cat == null) {
                                        System.out.println("No category found with provided name: " + categoryName);
                                        break;
                                    }

                                    System.out.println("Category found");

                                    String productName = ask("Name of the product", input);
                                    System.out.println("Cost of the product");
                                    double productPrice = input.nextDouble();
                                    System.out.println("Initial product quantity");
                                    int productQuantity = input.nextInt();
                                    input.nextLine();

                                    if (productPrice < 0 || productQuantity < 0) {
                                        System.out.println("Cost and quantity cannot be negative!");
                                        break;
                                    }
                                    if (productName.isEmpty()) {
                                        System.out.println("Product name cannot be empty");
                                        break;
                                    }
                                    boolean giaEsistente = cat.getAllProducts().stream()
                                            .anyMatch(p -> p.getName().equalsIgnoreCase(productName));
                                    if (giaEsistente) {
                                        System.out.println("A product with this name already exists in this category");
                                        break;
                                    }

                                    service.addProduct(productName, productPrice, productQuantity, cat);
                                    System.out.println("Product added");
                                    break;

                                case "3":
                                    new LoadOperation(service, movementService, input).exec();
                                    break;

                                case "4":
                                    new UnloadOperation(service, movementService, input).exec();
                                    break;

                                default:
                                    System.out.println("Unrecognized choice " + choice);

                            }
                        } while (!choice.equals("0"));
                        break;
                    case "3":
                        throw new FunctionNotImplementedYetException("The product update function it's in development and actually unavailable");
                    case "4":
                        throw new FunctionNotImplementedYetException("The category deletion function it's in development and actually unavailable");

                    case "5":
                        String searchedName = ask("Search the product to delete: ", input);
                        List<Product> searchResults = service.searchForName(searchedName);
                        Product product = ProductSelector.select(searchResults, input);
                        if (product == null) break;

                        boolean removed = service.removeProduct(product);
                        System.out.println(removed ? "Product removed correctly" : "Impossible to remove the product");
                        break;
                    case "6":

                        System.out.println("Select the filter");
                        System.out.println("1. For nama");
                        System.out.println("2. Under minimum stock");

                        choice = input.nextLine();

                        switch(choice){
                            case "1":
                                String searchChoice = ask("Search for name: ", input);
                                List<Product> searchChoiceResult = service.searchForName(searchChoice);
                                if(searchChoiceResult.isEmpty()){
                                    System.out.println("No elements found");
                                    break;
                                }
                                System.out.println("Results are:");
                                for(Product foundProduct : searchChoiceResult){
                                    System.out.println(foundProduct.getName());
                                }
                                break;

                            case "2":
                                String foundProducts = ask("Search products under minimum stock: ", input);
                                List<Product> results = service.search(new UnderStockSearchStrategy(Integer.parseInt(foundProducts)));
                                if(results.isEmpty()){
                                    System.out.println("No elements found");
                                    break;
                                }
                                System.out.println("Results are:");
                                for(Product underMinimumProduct : results){
                                    System.out.println(underMinimumProduct.getName() + " - " + underMinimumProduct.getQuantity() + " available" );
                                }
                                break;

                            default:
                                System.out.println("Unrecognized choice " + choice);
                        }
                        break;
                    case "7":
                        System.out.println("Exporting..");
                        service.exportInventory("./inventory.csv");
                        System.out.println("Data exported correctly");
                        break;

                    case "8":
                        System.out.println("Exporting movement history...");
                        movementService.exportHistory("./movement_history.csv");
                        System.out.println("History exported correctly");
                        break;

                    default:
                        System.out.println("Unrecognized choice: " + command);
                }
            } catch (InsufficientStockException e){
                LOGGER.log(Level.WARNING, "Rejected movement", e);
                System.out.println("Impossible operation: insufficient stock");

            } catch (FunctionNotImplementedYetException e) {
                LOGGER.log(Level.WARNING, "The user tries to use an unimplemented function", e);
                System.out.println(e.getMessage());

            } catch (NumberFormatException e) {
                LOGGER.log(Level.WARNING, "Numeric input invalid", e);
                System.out.println("Value is not valid: provide a number");

            } catch (IllegalArgumentException e) {
                LOGGER.log(Level.WARNING, "Argument not valid", e);
                System.out.println("Provided data is not valid, retry");

            } catch (Exception e) {
                LOGGER.log(Level.SEVERE, "Unexpected error", e);
                System.out.println("Unexpected error occured");
            }
        }
    }

    private void principalMenu(){
        System.out.println("\nWelcome");
        System.out.println("Select an option from the menu:");
        System.out.println("1. Inventory list");
        System.out.println("2. Insertion");
        System.out.println("3. Update");
        System.out.println("4. Delete category");
        System.out.println("5. Delete product");
        System.out.println("6. Search for");
        System.out.println("7. Export inventory in .csv");
        System.out.println("8. Export movement history in .csv");
        System.out.println("0. Exit");
        System.out.println("\nProceed with selection: ");
    }

    private void menuInserimento(){
        System.out.println("Select an insertion type:");
        System.out.println("1. Category");
        System.out.println("2. Product");
        System.out.println("3. Product Load");
        System.out.println("4. Product Unload");
        System.out.println("0. Exit");
    }

    private String ask(String phrase, Scanner input){
        System.out.println(phrase);
        return input.nextLine().trim();
    }


}
