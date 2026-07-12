import edu.epicode.magazzino.model.Category;
import edu.epicode.magazzino.model.MovementService;
import edu.epicode.magazzino.model.Product;
import edu.epicode.magazzino.model.exception.InsufficientStockException;
import edu.epicode.magazzino.model.factory.Unload;
import edu.epicode.magazzino.model.factory.MovementFactory;
import edu.epicode.magazzino.model.factory.Movement;
import edu.epicode.magazzino.model.factory.Load;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static edu.epicode.magazzino.model.factory.MovementFactory.create;
import static org.junit.jupiter.api.Assertions.*;

public class FactoryTest {
    private Product sedieV;
    private Product forchettaF;
    private Category cucina;
    private Movement movimento;
    private int newquant;
    private MovementService service;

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

        service = new MovementService();

    }

    @Test
    public void loadIncreaseTotal(){
        movimento = create(forchettaF, 100, "Distretto 8", MovementFactory.MovementType.LOAD);
        newquant = movimento.newStock(forchettaF.getTotalQuantity());

        assertEquals(300, newquant);
        assertInstanceOf(Load.class, movimento);
//        assertEquals(300, forchettaF.getTotalQuantity());
    }

    @Test
    public void unloadDecreaseTotal(){
        movimento = create(forchettaF, 100, "Magazzino", MovementFactory.MovementType.UNLOAD);
        service.updateStock(movimento);


        assertInstanceOf(Unload.class, movimento);
        assertEquals(103, cucina.getTotalQuantity());
        assertEquals(100, forchettaF.getTotalQuantity());
    }

    @Test
    public void excessiveUnloadDiscarded() {
        Movement movimento = create(forchettaF, 500, "Magazzino", MovementFactory.MovementType.UNLOAD);
        MovementService service = new MovementService();

        assertThrows(InsufficientStockException.class, () -> service.updateStock(movimento));
    }

    @Test
    public void stockUpdateTrackedOnHistory(){
        movimento = create(forchettaF, 100, "Magazzino", MovementFactory.MovementType.UNLOAD);
        service.updateStock(movimento);

        assertEquals(1, service.getHistory().size());
        assertSame(movimento, service.getHistory().get(0));
    }

    @Test
    public void rejectedStockUpdetDiscardedFromHistory(){
        Movement movimento = create(forchettaF, 500, "Magazzino", MovementFactory.MovementType.UNLOAD);

        assertThrows(InsufficientStockException.class, () -> service.updateStock(movimento));
        assertTrue(service.getHistory().isEmpty());
    }

    @Test
    public void retrievedHistoryListIsUnmodifiable(){
        movimento = create(forchettaF, 50, "Magazzino", MovementFactory.MovementType.UNLOAD);
        service.updateStock(movimento);

        List<Movement> storico = service.getHistory();
        assertThrows(UnsupportedOperationException.class, () -> storico.add(movimento));
    }

}
