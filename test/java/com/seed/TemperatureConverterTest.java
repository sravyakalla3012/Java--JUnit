package com.seed;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TemperatureConverterTest {

    @Test
    void testCelsiusToFahrenheit() {
        TemperatureConverter converter = new TemperatureConverter();
        assertEquals(32, converter.celsiusToFahrenheit(0));
        assertEquals(212, converter.celsiusToFahrenheit(100));
    }

    @Test
    void testFahrenheitToCelsius() {
        TemperatureConverter converter = new TemperatureConverter();
        assertEquals(0, converter.fahrenheitToCelsius(32));
        assertEquals(100, converter.fahrenheitToCelsius(212));
    }

    @Test
    void testNegativeCelsius() {
        TemperatureConverter converter = new TemperatureConverter();
        assertEquals(14, converter.celsiusToFahrenheit(-10));
    }

    @Test
    void testLargeFahrenheit() {
        TemperatureConverter converter = new TemperatureConverter();
        assertEquals(537.7777777777778, converter.fahrenheitToCelsius(1000));
    }

    @Test
    void testZeroEqualsThirtyTwo() {
        TemperatureConverter converter = new TemperatureConverter();
        assertEquals(32, converter.celsiusToFahrenheit(0));
    }
}