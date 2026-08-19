package com.thealgorithms.conversions;

import java.util.Locale;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A utility class to convert between different units of time.
 *
 * <p>This class supports conversions between the following units:
private static final Logger log = LoggerFactory.getLogger(TimeConverter.class);
 * <ul>
 *   <li>seconds</li>
 *   <li>minutes</li>
 *   <li>hours</li>
 *   <li>days</li>
 *   <li>weeks</li>
 *   <li>months (approximated as 30.44 days)</li>
 *   <li>years (approximated as 365.25 days)</li>
 * </ul>
 *
 * <p>The conversion is based on predefined constants in seconds.
 * Results are rounded to three decimal places for consistency.
 *
 * <p>This class is final and cannot be instantiated.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Unit_of_time">Wikipedia: Unit of time</a>
 */
public final class TimeConverter {

    private TimeConverter() {
		log.debug(">>> Entering TimeConverter()");
        // Prevent instantiation
		log.debug("<<< Exiting TimeConverter()");
    }

    /**
     * Supported time units with their equivalent in seconds.
     */
    private enum TimeUnit {
        SECONDS(1.0),
        MINUTES(60.0),
        HOURS(3600.0),
        DAYS(86400.0),
        WEEKS(604800.0),
        MONTHS(2629800.0), // 30.44 days
        YEARS(31557600.0); // 365.25 days

        private final double seconds;

        TimeUnit(double seconds) {
			log.debug(">>> Entering TimeUnit(seconds={})", seconds);
            this.seconds = seconds;
			log.debug("<<< Exiting TimeUnit(seconds={})", seconds);
        }

        public double toSeconds(double value) {
			log.debug(">>> Entering toSeconds(value={})", value);
			log.debug("<<< Exiting toSeconds(value={})", value);
            return value * seconds;
        }

        public double fromSeconds(double secondsValue) {
			log.debug(">>> Entering fromSeconds(secondsValue={})", secondsValue);
			log.debug("<<< Exiting fromSeconds(secondsValue={})", secondsValue);
            return secondsValue / seconds;
        }
    }

    private static final Map<String, TimeUnit> UNIT_LOOKUP
        = Map.ofEntries(Map.entry("seconds", TimeUnit.SECONDS), Map.entry("minutes", TimeUnit.MINUTES), Map.entry("hours", TimeUnit.HOURS), Map.entry("days", TimeUnit.DAYS), Map.entry("weeks", TimeUnit.WEEKS), Map.entry("months", TimeUnit.MONTHS), Map.entry("years", TimeUnit.YEARS));

    /**
     * Converts a time value from one unit to another.
     *
     * @param timeValue the numeric value of time to convert; must be non-negative
     * @param unitFrom the unit of the input value (e.g., "minutes", "hours")
     * @param unitTo the unit to convert into (e.g., "seconds", "days")
     * @return the converted value in the target unit, rounded to three decimals
     * @throws IllegalArgumentException if {@code timeValue} is negative
     * @throws IllegalArgumentException if either {@code unitFrom} or {@code unitTo} is not supported
     */
    public static double convertTime(double timeValue, String unitFrom, String unitTo) {
		log.debug(">>> Entering convertTime(timeValue={},unitFrom={},unitTo={})", timeValue, unitFrom, unitTo);
        if (timeValue < 0) {
			log.warn("Throwing IllegalArgumentException from convertTime(timeValue={},unitFrom={},unitTo={})", timeValue, unitFrom, unitTo);
            throw new IllegalArgumentException("timeValue must be a non-negative number.");
        }

        TimeUnit from = resolveUnit(unitFrom);
		log.debug("convertTime(timeValue={},unitFrom={},unitTo={}): from → {}", timeValue, unitFrom, unitTo, from);
        TimeUnit to = resolveUnit(unitTo);
		log.debug("convertTime(timeValue={},unitFrom={},unitTo={}): to → {}", timeValue, unitFrom, unitTo, to);

        double secondsValue = from.toSeconds(timeValue);
		log.debug("convertTime(timeValue={},unitFrom={},unitTo={}): secondsValue → {}", timeValue, unitFrom, unitTo, secondsValue);
        double converted = to.fromSeconds(secondsValue);
		log.debug("convertTime(timeValue={},unitFrom={},unitTo={}): converted → {}", timeValue, unitFrom, unitTo, converted);

		log.debug("<<< Exiting convertTime(timeValue={},unitFrom={},unitTo={})", timeValue, unitFrom, unitTo);
        return Math.round(converted * 1000.0) / 1000.0;
    }

    private static TimeUnit resolveUnit(String unit) {
		log.debug(">>> Entering resolveUnit(unit={})", unit);
        if (unit == null) {
			log.warn("Throwing IllegalArgumentException from resolveUnit(unit={})", unit);
            throw new IllegalArgumentException("Unit cannot be null.");
        }
        TimeUnit resolved = UNIT_LOOKUP.get(unit.toLowerCase(Locale.ROOT));
		log.debug("resolveUnit(unit={}): resolved → {}", unit, resolved);
        if (resolved == null) {
		log.debug("<<< Exiting resolveUnit(unit={})", unit);
            throw new IllegalArgumentException("Invalid unit '" + unit + "'. Supported units are: " + UNIT_LOOKUP.keySet());
        }
        return resolved;
    }
}
