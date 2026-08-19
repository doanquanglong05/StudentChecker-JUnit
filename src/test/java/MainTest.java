import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    void testEvenNumber() {
        assertTrue(Main.isEven(2));
    }

    @Test
    void testOddNumber() {
        assertFalse(Main.isEven(3));
    }
}