import edu.epicode.magazzino.model.Category;
import edu.epicode.magazzino.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IteratorTest {
    private Product sedieV;
    private Product forchettaF;
    private Product cucchiaioT;
    private Category cucina;
    private Category posate;
    private Category forchette;
    private Category arredamento;

    @BeforeEach
    public void setUp(){
        sedieV = new Product.ProductBuilder("Sedia verde", 59.99)
                .setQuantity(5)
                .build();

        forchettaF = new Product.ProductBuilder("Forchetta falangette", 1.99)
                .setQuantity(200)
                .build();

        cucchiaioT = new Product.ProductBuilder("Cucchiaio tart", 2.99)
                .setQuantity(34)
                .build();

        cucina = new Category("Cucina");
        posate = new Category("Posate");
        forchette = new Category("Forchette");
        arredamento = new Category("Arredamento cucina");

        cucina.addUnit(posate);
        cucina.addUnit(forchette);
        cucina.addUnit(arredamento);

        arredamento.addUnit(sedieV);

        forchette.addUnit(forchettaF);
        posate.addUnit(cucchiaioT);

    }

    @Test
    public void getAllProduct(){
        assertEquals(3, cucina.getAllProducts().size());
    }
    @Test
    public void totalQuantityAllProducts(){
    assertEquals(239, cucina.getTotalQuantity());
    }

    @Test
    public void checkAllProducts() {
        int count = 0;
        int sommaQuantita = 0;
        for (Product p : cucina) {     // funziona solo se Category è Iterable<Product>
            count++;
            sommaQuantita += p.getTotalQuantity();
        }
        assertEquals(3, count);
        assertEquals(239, sommaQuantita);
    }
}
