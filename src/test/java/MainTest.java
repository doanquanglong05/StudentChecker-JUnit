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

    @Test
    void testAnotherEvenNumber() {
        assertTrue(Main.isEven(10));
    }

    @Test
    void testAnotherOddNumber() {
        assertFalse(Main.isEven(7));
    }
}