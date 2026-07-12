## Diagramma delle Classi

```mermaid
classDiagram
    class StoredUnit {
        <<interface>>
        +showDetails()
        +getTotalQuantity() int
        +getTotalCost() double
        +collectProducts(List~Product~)
    }
    class Category {
        -String name
        -List~StoredUnit~ units
        +addUnit(StoredUnit)
        +removeUnit(StoredUnit)
        +removeProductRecursive(Product) boolean
        +getAllProducts() List~Product~
        +getAllCategories() List~Category~
        +iterator() Iterator~Product~
    }
    class Product {
        -String name
        -double cost
        -int quantity
        +getName() String
        +getQuantity() int
        +getCost() double
    }
    StoredUnit <|.. Category
    StoredUnit <|.. Product
    Category o-- StoredUnit : contiene
    Category ..|> Iterable~Product~

    class ProductIterator
    ProductIterator ..|> Iterator~Product~
    Category ..> ProductIterator : crea

    class Movement {
        <<abstract>>
        #Product product
        #int quantity
        #LocalDateTime date
        #String destination
        +newStock(int actualStock) int
        +getProduct() Product
        +getQuantity() int
        +getDate() LocalDateTime
        +getDestination() String
    }
    class Load {
        +newStock(int) int
    }
    class Unload {
        +newStock(int) int
    }
    class MovementFactory {
        +create(Product, int, String, MovementType)$ Movement
    }
    class MovementType {
        <<enumeration>>
        LOAD
        UNLOAD
    }
    Movement <|-- Load
    Movement <|-- Unload
    MovementFactory ..> Movement : crea
    MovementFactory ..> MovementType

    class MovementService {
        -List~Movement~ history
        +load(Product, int, String)
        +unload(Product, int, String)
        +updateStock(Movement)
        +getHistory() List~Movement~
        +exportHistory(String)
    }
    MovementService ..> MovementFactory
    MovementService ..> MovementHistoryWriter
    MovementService o-- Movement : history

    class ProductSearchStrategy {
        <<interface>>
        +filtered(List~Product~) List~Product~
    }
    class SearchByNameStrategy
    class UnderStockSearchStrategy
    ProductSearchStrategy <|.. SearchByNameStrategy
    ProductSearchStrategy <|.. UnderStockSearchStrategy

    class MovementOperation {
        <<abstract>>
        #WarehouseService service
        #MovementService movementService
        #Scanner input
        +exec() final
        #getLabel()* String
        #getSearchVerb()* String
        #getQuantityVerb()* String
        #getPassedVerb()* String
        #applyMovement(Product, int)*
    }
    class LoadOperation
    class UnloadOperation
    MovementOperation <|-- LoadOperation
    MovementOperation <|-- UnloadOperation
    MovementOperation --> WarehouseService
    MovementOperation --> MovementService
    MovementOperation ..> ProductSelector

    class Registry~T~ {
        -Map~String, T~ byName
        +register(String, T)
        +find(String) Optional~T~
        +contains(String) boolean
    }

    class WarehouseService {
        -Category root
        -Registry~Category~ categoryRegistry
        +addCategory(String)
        +addProduct(String, double, int, Category)
        +removeProduct(Product) boolean
        +searchForCategory(String) Category
        +searchForName(String) List~Product~
        +search(ProductSearchStrategy) List~Product~
        +getProducts()
        +exportInventory(String)
        +totalQuantity() int
    }
    WarehouseService o-- Category : root
    WarehouseService *-- Registry : categoryRegistry
    WarehouseService ..> ProductSearchStrategy
    WarehouseService ..> InventoryWriter

    class WarehouseCLI {
        -WarehouseService service
        -MovementService movementService
        +start()
    }
    WarehouseCLI --> WarehouseService
    WarehouseCLI --> MovementService
    WarehouseCLI ..> LoadOperation
    WarehouseCLI ..> UnloadOperation
    WarehouseCLI ..> ProductSelector
    WarehouseCLI ..> UnderStockSearchStrategy

    class ProductSelector {
        +select(List~Product~, Scanner)$ Product
    }
    class InventoryWriter {
        +writeFile(Category, String)$
    }
    class InventoryReader {
        +loadFile(WarehouseService, String)$
    }
    class MovementHistoryWriter {
        +write(List~Movement~, String)$
    }
    class InventoryMonitor {
        -WarehouseService service
        -int minimumStock
        -ScheduledExecutorService scheduler
        +start(long)
        +stop()
    }
    InventoryMonitor ..> UnderStockSearchStrategy
    InventoryMonitor --> WarehouseService

    class Main {
        +main(String[])$
    }
    Main ..> Category
    Main ..> WarehouseService
    Main ..> MovementService
    Main ..> WarehouseCLI
    Main ..> InventoryMonitor
    Main ..> InventoryReader
    Main ..> LogConfig
```