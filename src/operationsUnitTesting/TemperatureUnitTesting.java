package operationsUnitTesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import operationsLibrary.TemperatureConverter;

public class TemperatureUnitTesting {

    @Test
    void testCelsiusToFahrenheit() {
        // Arrange
        double celsius = 0.0;
        double expected = 32.0;
        // Act
        double actual = TemperatureConverter.celsiusToFahrenheit(celsius);
        // Assert
        assertEquals(expected, actual, 0.001);
    }

    @Test
    void testFahrenheitToCelsius() {
        // Arrange
        double fahrenheit = 32.0;
        double expected = 0.0;
        // Act
        double actual = TemperatureConverter.fahrenheitToCelsius(fahrenheit);
        // Assert
        assertEquals(expected, actual, 0.001);
    }
}