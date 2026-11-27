package de.bartkmq;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void divide_wholeDoubleNumber() {
        // GIVEN (was haben wir?)
        double n1 = 6;
        double n2 = 2;
        double exptected = 3.0;
        // WHEN (was kriegen wir?)
        double actual = Main.divide(n1, n2);

        // THEN (was erwarten wir?)
        assertEquals(exptected, actual, 0.0001);
    }

    @Test
    void divide_doubleNumber() {
        assertEquals(1.64705882353, Main.divide(5.6, 3.4), 0.0001);
    }

    @Test
    void divide_isNaN() {
        assertFalse(Double.isNaN(Main.divide(45654.56, 7567675.45)));
    }

    @Test
    void divide_divideByZeroThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> Main.divide(2.0, 0.0));
    }

    @Test
    void divide_divideByNumbersDoesNotThrow() {
        assertDoesNotThrow(() -> Main.divide(2.0, 5.0));
    }

    @Test
    void getFirstLetter_nullArgumentReturnNull() {
        assertNull(Main.getFirstLetter(null));
    }

    @Test
    void getFirstLetter_returnsFirstLetter() {
        assertEquals('a', Main.getFirstLetter("abc"));
    }
}