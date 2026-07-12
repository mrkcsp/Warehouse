import edu.epicode.magazzino.model.registry.Registry;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RegistryTest {

    @Test
    void findReturnsRegisteredData() {
        Registry<String> registry = new Registry<>();
        registry.register("Cucina", "valoreAssociato");

        assertEquals("valoreAssociato", registry.find("Cucina").orElseThrow());
    }

    @Test
    void findAndContainsAreCaseInsensitive() {
        Registry<String> registry = new Registry<>();
        registry.register("Cucina", "x");

        assertTrue(registry.contains("CUCINA"));
        assertTrue(registry.find("cucina").isPresent());
    }

    @Test
    void findOnNonPresentKeyReturnsEmpty() {
        Registry<String> registry = new Registry<>();
        assertTrue(registry.find("Assente").isEmpty());
    }
}