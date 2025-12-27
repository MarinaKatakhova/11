package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MultiplierTest {

    @Test
    public void testMultiplyPositiveNumbers() {
        assertEquals(6, Multiplier.multiply(2, 3));
    }

    @Test
    public void testMultiplyNegativeNumbers() {
        assertEquals(6, Multiplier.multiply(-2, -3));
    }

    @Test
    public void testMultiplyPositiveAndNegative() {
        assertEquals(-6, Multiplier.multiply(2, -3));
    }

    @Test
    public void testMultiplyByZero() {
        assertEquals(0, Multiplier.multiply(5, 0));
    }

    @Test
    public void testMultiplyLargeNumbers() {
        assertEquals(1000000, Multiplier.multiply(1000, 1000));
    }
}
