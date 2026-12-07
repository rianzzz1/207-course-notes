import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemperatureBoundaryTest {
  @Test
  void negativeAndFractionalTemperaturesConvertWithoutIntegerTruncation() {
    assertEquals(-40.0, Temperature.fromFahrenheit(-40).getCelsius(), 1e-9);
    assertEquals(-40.0, Temperature.fromCelsius(-40).getFahrenheit(), 1e-9);
    assertEquals(37.0, Temperature.fromFahrenheit(98.6).getCelsius(), 1e-9);
  }
}
