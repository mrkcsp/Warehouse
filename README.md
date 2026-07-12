# Warehouse — Inventory Management (Java CLI)

A Java CLI application for managing a warehouse, organized as a tree structure
of Categories containing either Products or other Categories (Composite pattern).
It supports adding items, stock-in/stock-out movements with stock level checks,
searching by name and for low-stock items, deleting products, exporting
inventory and movement history to CSV, automatic data loading at startup,
and a background monitor that alerts (via logs and console) when products
fall below stock thresholds.

## Requirements and Execution

- **JDK 21** (compilation target specified in `pom.xml`); also tested on
  **JDK 25**. Note that Mockito requires a version of ByteBuddy compatible
  with the JDK used to run tests; the `pom.xml` explicitly forces
  `byte-buddy`/`byte-buddy-agent` to version 1.18.3 (overriding the older
  transitive version brought in by Mockito) specifically to ensure tests
  run correctly on recent JDKs like version 25.
- **Maven**


Upon startup, the app looks for `./inventario.csv`: if it exists, it reloads
categories and products; otherwise, it starts with an empty warehouse
(no error, just an informational message). ## Functionality (main menu)

1. **List** — print categories and products
2. **Add** — submenu: Category, Product, Stock-in, Stock-out
3. **Edit** — *not yet implemented*
4. **Delete Category** — *not yet implemented*
5. **Delete Product** — search by name + selection + removal from tree
6. **Search by** — Name or Low Stock
7. **Export Inventory** — writes `./inventario.csv`
8. **Export Movement History** — writes `./storico_movimenti.csv` for the session
0. **Exit**


## Use Cases and Actors

Actor: Warehouse Worker.

- UC-000 Start System (logging setup, initial data loading, CLI startup)
- UC-001 View List (Menu 1)
- UC-002 Add Category/Product (Menu 2)
- UC-003 Manage Movement — Stock-in/Stock-out via Factory (Menu 2 → 3/4)
- UC-004 Search Products (Menu 6) — EXT-001 by Name, EXT-002 Low Stock
- UC-005 Delete Product (Menu 5)
- UC-006 Export Inventory / Movement History (Menu 7 / 8)
- UC-007 Record Log (cross-cutting)

## Architecture

Layered application — see `docs/architectura-diagram.md` for the complete
diagram:

- **Presentation**: `Main`, `WarehouseCLI`, `ProductSelector`
- **Service**: `WarehouseService` (categories/products/search/export),
  `MovementService` (movements + history)
- **Domain**: `Category`, `Product`, `StoredUnit`, `Movement`+`Load`/`Unload`,
  `MovementFactory`, the `*Strategy` classes, `Registry<T>`
- **Infrastructure**: `InventoryReader`/`InventoryWriter`,
  `MovementHistoryWriter`, `LogConfig`, `InventoryMonitor`

The class diagram is in `docs/class-diagram.md`.

## Design Decisions and Patterns

**Factory** — `MovementFactory.create(...)` creates a `Load` (adds stock) or
`Unload` (subtracts stock) based on `MovementType`, decoupling the CLI and
service layers from concrete movement classes.

**Composite** — `StoredUnit` (component), `Category` (composite, containing
other `StoredUnit`s), `Product` (leaf): total quantity and cost are calculated
recursively across a tree of arbitrary depth, without the caller needing to
know the structure.

**Iterator** — `ProductIterator` + `Category implements Iterable<Product>`:
enables `for (Product p : categoria)` syntax without exposing the tree
flattening logic.

**Exception Shielding** — technical exceptions (I/O, invalid index) and
domain exceptions (`InsufficientStockException`,
`FunctionNotImplementedYetException`, `ExportException`) are caught at
boundaries and logged with full stack traces, while the user receives only a
clean message; stack traces are never displayed on screen.

**Builder** — `Product.ProductBuilder`: private constructor, optional
quantity (default 0). **Strategy** — `ProductSearchStrategy` with `SearchByNameStrategy` (case-insensitive
substring) and `UnderStockSearchStrategy` (below threshold): the search
criterion is selected at runtime.

**Template Method** — `MovementOperation` with `LoadOperation`/`UnloadOperation`:
loading and unloading share the same interactive flow (search → select →
show current stock → ask for quantity → apply → show result);
subclasses differ only in labels and the specific movement applied.

**Generics** — `Registry<T>`: a generic name-to-object index used for
categories, ensuring `searchForCategory` is O(1) rather than an O(n)
tree scan.

**Multithreading** — `InventoryMonitor` runs on a dedicated
`ScheduledExecutorService` and periodically checks stock levels (reusing
`UnderStockSearchStrategy`) without blocking the menu; alerts are sent to
both the log and the console (appearing non-blockingly, even during input).
`Category.units` is a `CopyOnWriteArrayList` to allow safe concurrent
reads by the monitor thread while the CLI modifies the tree.

**Mockito** — `MovementServiceMockitoTest` isolates `MovementService` by mocking
`Movement`, verifying that stock is updated with the value calculated from
the movement and that a negative value triggers an exception.

**Java I/O** — `InventoryWriter`/`InventoryReader`
export and reload the inventory in CSV format (using `;` as the separator
and a decimal comma), while `MovementHistoryWriter` exports the movement history;

**Logging** — `LogConfig` (appends to `logs.txt`); every caught exception
is logged along with the full throwable.

Key classes include Javadoc explaining the design pattern used.

## Persistence

The state resides in memory during execution. Files used:

- `inventario.csv` — written via menu option 7, **automatically reloaded at startup**
  (`category;name;cost;quantity`)
- `storico_movimenti.csv` — written via menu option 8
  (`date;type;product;quantity;destination`)
- `logs.txt` — application log

## Testing

JUnit 5 (+ Mockito) suite: `CompositeTest`, `FactoryTest`, `IteratorTest`,
`StrategyTest`, `RegistryTest`, `WarehouseServiceTest`, `LoggerTest`,
`InventoryFileCreationReadTest` (export→reload), and
`MovementServiceMockitoTest`.

## Known Limitations and Future Developments

- Product/category modification and category deletion are not yet implemented.
- Categories created via the CLI are always direct children of "Warehouse": the
  Composite structure supports nesting, but the menu does not yet expose this.
- The stock monitor uses fixed-interval polling; an Observer pattern would
  be more responsive to changes.
- `Registry<T>` indexes only categories; product searching still relies on the tree structure.