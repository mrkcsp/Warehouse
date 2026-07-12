import edu.epicode.magazzino.model.Category;
import edu.epicode.magazzino.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CompositeTest {

    private Product sedieV;
    private Product forchettaF;
    private Category cucina;

    @BeforeEach
    public void setUp(){
         sedieV = new Product.ProductBuilder("Sedia verde", 59.99)
                .setQuantity(3)
                .build();

         forchettaF = new Product.ProductBuilder("Forchetta falangette", 1.99)
                .setQuantity(200)
                .build();

         cucina = new Category("Cucina");

        cucina.addUnit(sedieV);
        cucina.addUnit(forchettaF);
    }

    @Test
    public void totalQuantitySumAllProducts(){
        assertEquals(203, cucina.getTotalQuantity());
        assertEquals(577.97, cucina.getTotalCost(), 0.001);
    }

    @Test
    public void emptyCategoryReturnZero(){
        Category vuoto = new Category("Vuoto");
        assertEquals(0, vuoto.getTotalQuantity());
        assertEquals(0, vuoto.getTotalCost(), 0.001);

    }

    @Test
    public void totalWithRemovedProduct(){
        cucina.removeUnit(sedieV);

        assertEquals(200, cucina.getTotalQuantity());
        assertEquals(398.00, cucina.getTotalCost(), 0.001);
    }


}
