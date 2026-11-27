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
}