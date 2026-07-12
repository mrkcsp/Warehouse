import edu.epicode.magazzino.WarehouseService;
import edu.epicode.magazzino.model.Category;
import edu.epicode.magazzino.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WarehouseServiceTest {
    private WarehouseService service;

    @BeforeEach
    void setUp() {
        service = new WarehouseService(new Category("Magazzino"));
    }

    @Test
    void addCategorySearchCheck() {
        service.addCategory("Cucina");
        assertNotNull(service.searchForCategory("cucina"));
    }

    @Test
    void searchForCategoryReturnsNullIfNoCategoryFound() {
        assertNull(service.searchForCategory("Non esiste"));
    }

    @Test
    void addProductSearchCheck() {
        service.addCategory("Cucina");
        Category cucina = service.searchForCategory("Cucina");
        service.addProduct("Sedia", 10.0, 5, cucina);

        List<Product> risultati = service.searchForName("Sedia");
        assertEquals(1, risultati.size());
        assertEquals(5, service.totalQuantity());
    }

    @Test
    void removedProductSearchCheck() {
        service.addCategory("Cucina");
        Category cucina = service.searchForCategory("Cucina");
        service.addProduct("Sedia", 10.0, 5, cucina);
        Product sedia = service.searchForName("Sedia").get(0);

        assertTrue(service.removeProduct(sedia));
        assertTrue(service.searchForName("Sedia").isEmpty());
    }

    @Test
    void removeInexistentProductReturnsFalse() {
        Product fantasma = new Product.ProductBuilder("Fantasma", 1.0).build();
        assertFalse(service.removeProduct(fantasma));
    }
}