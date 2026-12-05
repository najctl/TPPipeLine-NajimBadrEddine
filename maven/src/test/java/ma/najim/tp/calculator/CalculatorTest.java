package ma.najim.tp.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    @Test
    void addsNumbers() {
        assertEquals(12, Calculator.add(8, 4));
    }

    @Test
    void subtractsNumbers() {
        assertEquals(4, Calculator.subtract(8, 4));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(32, Calculator.multiply(8, 4));
    }

    @Test
    void dividesNumbers() {
        assertEquals(2.0, Calculator.divide(8, 4));
    }

    @Test
    void rejectsDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.divide(8, 0));
    }
}
