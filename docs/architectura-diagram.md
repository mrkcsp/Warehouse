## Diagramma Architetturale (a livelli)

```mermaid
flowchart TB
    subgraph Presentazione
        Main
        WarehouseCLI
        ProductSelector
        MovementOperation
    end
    subgraph Servizio
        WarehouseService
        MovementService
    end
    subgraph Dominio
        Category
        Product
        StoredUnit
        Movement
        MovementFactory
        ProductSearchStrategy
        Registry
    end
    subgraph Infrastruttura
        InventoryWriter
        InventoryReader
        MovementHistoryWriter
        LogConfig
        InventoryMonitor
    end

    Main --> WarehouseCLI
    Main --> InventoryReader
    Main --> InventoryMonitor
    Main --> LogConfig
    WarehouseCLI --> WarehouseService
    WarehouseCLI --> MovementService
    WarehouseCLI --> ProductSelector
    WarehouseCLI --> MovementOperation
    MovementOperation --> MovementService
    MovementOperation --> ProductSelector
    WarehouseService --> Category
    WarehouseService --> Registry
    WarehouseService --> InventoryWriter
    WarehouseService --> ProductSearchStrategy
    MovementService --> MovementFactory
    MovementService --> MovementHistoryWriter
    InventoryMonitor --> WarehouseService
    InventoryMonitor --> ProductSearchStrategy
    InventoryReader --> WarehouseService
```