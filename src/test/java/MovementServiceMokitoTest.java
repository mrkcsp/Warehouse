import edu.epicode.magazzino.model.MovementService;
import edu.epicode.magazzino.model.Product;
import edu.epicode.magazzino.model.exception.InsufficientStockException;
import edu.epicode.magazzino.model.factory.Movement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MovementServiceMockitoTest {

    @Test
    void updateStockWithDataFromMovement() {
        Product prodotto = new Product.ProductBuilder("Sedia", 20.0).setQuantity(10).build();

        Movement movimentoFinto = mock(Movement.class);
        when(movimentoFinto.getProduct()).thenReturn(prodotto);
        when(movimentoFinto.newStock(10)).thenReturn(15);

        new MovementService().updateStock(movimentoFinto);

        assertEquals(15, prodotto.getQuantity());
        verify(movimentoFinto).newStock(10);
    }

    @Test
    void updateStockThrowsExceptionOnNegativeValue() {
        Product prodotto = new Product.ProductBuilder("Tavolo", 50.0).setQuantity(5).build();

        Movement movimentoFinto = mock(Movement.class);
        when(movimentoFinto.getProduct()).thenReturn(prodotto);
        when(movimentoFinto.newStock(5)).thenReturn(-3);

        assertThrows(InsufficientStockException.class,
                () -> new MovementService().updateStock(movimentoFinto));
    }
}