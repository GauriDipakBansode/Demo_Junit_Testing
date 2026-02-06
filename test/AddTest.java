package test;
import src.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AddTest {

    @Test
    void testAddNumbers() {
        Add add = new Add();
        int result = add.addNumbers(10, 20);

        // Expected value is 30
        assertEquals(30, result);
    }
}

