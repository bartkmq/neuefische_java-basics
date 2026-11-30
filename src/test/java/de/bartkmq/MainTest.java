package de.bartkmq;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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

    // Test driven development (TDD)
    // test für sum vor implementierung schreiben
    @Test
    void sum_returnsSum() {
        assertEquals(3, Main.sum(1, 2));
    }

    @Test
    void isEven_returnsTrueOnEvenNumber() {
        assertTrue(Main.isEven(12));
    }

    @Test
    void isEven_returnsFalseOnOddNumber() {
        assertFalse(Main.isEven(17));
    }

    @Test
    void reverseString_reversesStringWithNumbers() {
        assertEquals("321cba", Main.reverseString("abc123"));
    }

    @Test
    void reverseString_doesNotThrowOnEmptyString() {
        assertDoesNotThrow(() -> Main.reverseString(""));
    }

    @Test
    void isPalindrome_TrueOnPalindrome() {
        assertTrue(Main.isPalindrome("Otto"));
        assertTrue(Main.isPalindrome("Bob"));
        assertTrue(Main.isPalindrome("abccba"));
        assertTrue(Main.isPalindrome("Saippuakivikauppias"));
        assertTrue(Main.isPalindrome("Tattarrattat"));
        assertTrue(Main.isPalindrome(""));
    }

    @Test
    void isPalindrome_FalseOnNotPalindrome() {
        assertFalse(Main.isPalindrome("Java"));
        assertFalse(Main.isPalindrome("adca"));
        assertFalse(Main.isPalindrome("abc"));
        assertFalse(Main.isPalindrome("abcb"));
        assertFalse(Main.isPalindrome("abccb"));
        assertFalse(Main.isPalindrome("abcbaa"));
        assertFalse(Main.isPalindrome("Pneumonoultramicroscopicsilicovolcanoconiosis"));
        assertFalse(Main.isPalindrome("a"));
        assertFalse(Main.isPalindrome("1"));
    }

    @Test
    void countVowels_returnsCorrectCount() {
        assertEquals(0, Main.countVowels("mfvklmsdkmxfb"));
        assertEquals(5, Main.countVowels("vbcmklaakfdgliojdfu"));
        assertEquals(0, Main.countVowels("546796745564456456"));
        assertEquals(0, Main.countVowels(""));
    }

    @Test
    void factorial_returnsCorrectFactorial() {
        assertEquals(1, Main.factorial(1));
        assertEquals(2, Main.factorial(2));
        assertEquals(120, Main.factorial(5));
        assertEquals(5040, Main.factorial(7));
        assertEquals(2432902008176640000L, Main.factorial(20));
    }

    @Test
    void factorial_returnsOneOnZero() {
        assertEquals(1, Main.factorial(0));
    }

    @Test
    void fibonacci_returnsCorrectFibonacci() {
        assertEquals(0, Main.fibonacci(0));
        assertEquals(1, Main.fibonacci(1));
        assertEquals(8, Main.fibonacci(6));
    }

    @ParameterizedTest(name = "fibonacci({0}) = {1}")
    @CsvSource({
            "0, 0",
            "1, 1",
            "6, 8"
    })
    void fibonacci_returnsCorrectFibonacciParam(int param, int expected) {
        assertEquals(expected, Main.fibonacci(param));
    }

    @Test
    void mergeArrays_returnsCorrectMergedArrays() {
        assertArrayEquals(new int[]{1, 2, 3, 4}, Main.mergeArrays(new int[]{1, 2}, new int[]{3, 4}));
        assertArrayEquals(new int[]{1, 2, 3}, Main.mergeArrays(new int[]{1, 2}, new int[]{3}));
        assertArrayEquals(new int[]{2, 3, 4}, Main.mergeArrays(new int[]{2}, new int[]{3, 4}));
        assertArrayEquals(new int[]{}, Main.mergeArrays(new int[]{}, new int[]{}));
        assertArrayEquals(new int[]{2}, Main.mergeArrays(new int[]{2}, new int[]{}));
        assertArrayEquals(new int[]{3}, Main.mergeArrays(new int[]{}, new int[]{3}));
    }
}