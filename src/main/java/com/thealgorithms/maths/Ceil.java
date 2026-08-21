package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class to compute the ceiling of a given number.
 */
public final class Ceil {
private static final Logger log = LoggerFactory.getLogger(Ceil.class);

    private Ceil() {
	log.debug(">>> Entering Ceil()");
    }

    /**
     * Returns the smallest double value that is greater than or equal to the input.
     * Equivalent to mathematical ⌈x⌉ (ceiling function).
     *
     * @param number the number to ceil
     * @return the smallest double greater than or equal to {@code number}
     */
    public static double ceil(double number) {
		log.debug(">>> Entering ceil(number={})", number);
        if (Double.isNaN(number) || Double.isInfinite(number) || number == 0.0 || number < Integer.MIN_VALUE || number > Integer.MAX_VALUE) {
            return number;
        }

        if (number < 0.0 && number > -1.0) {
            return -0.0;
        }

        long intPart = (long) number;
		log.debug("ceil(number={}): intPart → {}", number, intPart);
        if (number > 0 && number != intPart) {
            return intPart + 1.0;
        } else {
			log.debug("<<< Exiting ceil(number={})", number);
            return intPart;
        }
    }
}
