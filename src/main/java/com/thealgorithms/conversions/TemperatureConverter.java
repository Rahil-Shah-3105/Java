package com.thealgorithms.conversions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A utility class to convert between different temperature units.
 *
 * <p>This class supports conversions between the following units:
private static final Logger log = LoggerFactory.getLogger(TemperatureConverter.class);
 * <ul>
 *   <li>Celsius</li>
 *   <li>Fahrenheit</li>
 *   <li>Kelvin</li>
 * </ul>
 *
 * <p>This class is final and cannot be instantiated.
 *
 * @author krishna-medapati (https://github.com/krishna-medapati)
 * @see <a href="https://en.wikipedia.org/wiki/Conversion_of_scales_of_temperature">Wikipedia: Temperature Conversion</a>
 */
public final class TemperatureConverter {

    private TemperatureConverter() {
	log.debug(">>> Entering TemperatureConverter()");
    }

    public static double celsiusToFahrenheit(double celsius) {
		log.debug(">>> Entering celsiusToFahrenheit(celsius={})", celsius);
		log.debug("<<< Exiting celsiusToFahrenheit(celsius={})", celsius);
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public static double celsiusToKelvin(double celsius) {
		log.debug(">>> Entering celsiusToKelvin(celsius={})", celsius);
		log.debug("<<< Exiting celsiusToKelvin(celsius={})", celsius);
        return celsius + 273.15;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
		log.debug(">>> Entering fahrenheitToCelsius(fahrenheit={})", fahrenheit);
		log.debug("<<< Exiting fahrenheitToCelsius(fahrenheit={})", fahrenheit);
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static double fahrenheitToKelvin(double fahrenheit) {
		log.debug(">>> Entering fahrenheitToKelvin(fahrenheit={})", fahrenheit);
		log.debug("<<< Exiting fahrenheitToKelvin(fahrenheit={})", fahrenheit);
        return (fahrenheit - 32.0) * 5.0 / 9.0 + 273.15;
    }

    public static double kelvinToCelsius(double kelvin) {
		log.debug(">>> Entering kelvinToCelsius(kelvin={})", kelvin);
		log.debug("<<< Exiting kelvinToCelsius(kelvin={})", kelvin);
        return kelvin - 273.15;
    }

    public static double kelvinToFahrenheit(double kelvin) {
		log.debug(">>> Entering kelvinToFahrenheit(kelvin={})", kelvin);
		log.debug("<<< Exiting kelvinToFahrenheit(kelvin={})", kelvin);
        return (kelvin - 273.15) * 9.0 / 5.0 + 32.0;
    }
}
