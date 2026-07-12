import edu.epicode.magazzino.model.logger.LogConfig;
import org.junit.jupiter.api.Test;

import java.util.logging.FileHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

public class LoggerTest {

    @Test
    void setupAddFileHandlerAtLogger() {
        LogConfig.setup();

        Logger root = Logger.getLogger("");
        Handler[] handlers = root.getHandlers();

        assertTrue(handlers.length > 0);
        assertInstanceOf(FileHandler.class, handlers[0]);
        assertEquals(Level.WARNING, root.getLevel());
    }
}