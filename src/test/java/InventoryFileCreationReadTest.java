import edu.epicode.magazzino.WarehouseService;
import edu.epicode.magazzino.model.Category;
import edu.epicode.magazzino.model.javaIO.InventoryReader;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class InventoryFileCreationReadTest {

        @Test
        void exportDataAndReloadState() throws Exception {
            File temp = File.createTempFile("inventario-test", ".csv");
            temp.deleteOnExit();

            WarehouseService scrittore = new WarehouseService(new Category("Magazzino"));
            scrittore.addCategory("Cucina");
            scrittore.addProduct("Sedia", 10.0, 5, scrittore.searchForCategory("Cucina"));
            scrittore.exportInventory(temp.getAbsolutePath());

            WarehouseService lettore = new WarehouseService(new Category("Magazzino"));
            InventoryReader.loadFile(lettore, temp.getAbsolutePath());

            List<?> risultati = lettore.searchForName("Sedia");
            assertEquals(1, risultati.size());
            assertEquals(5, lettore.totalQuantity());
        }
}
