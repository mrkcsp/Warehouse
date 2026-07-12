import edu.epicode.magazzino.model.Product;
import edu.epicode.magazzino.model.strategy.SearchByNameStrategy;
import edu.epicode.magazzino.model.strategy.UnderStockSearchStrategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StrategyTest {
    private final Product sedia = new Product.ProductBuilder("Sedia verde", 10.0).setQuantity(3).build();
    private final Product tavolo = new Product.ProductBuilder("Tavolo", 50.0).setQuantity(20).build();
    private final List<Product> prodotti = List.of(sedia, tavolo);

    @Test
    void findByNameIsCaseInsensitive() {
        List<Product> risultati = new SearchByNameStrategy("SEDIA").filtered(prodotti);
        assertEquals(1, risultati.size());
        assertEquals("Sedia verde", risultati.get(0).getName());
    }

    @Test
    void underMinimumStockSearch() {
        List<Product> risultati = new UnderStockSearchStrategy(10).filtered(prodotti);
        assertEquals(1, risultati.size());
        assertEquals("Sedia verde", risultati.get(0).getName());
    }
}