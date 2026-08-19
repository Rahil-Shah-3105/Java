package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A utility to check if a given number is power of two or not. For example 8,16
 * etc.
 */
public final class PowerOfTwoOrNot {
	private static final Logger log = LoggerFactory.getLogger(PowerOfTwoOrNot.class);
    private PowerOfTwoOrNot() {
	log.debug(">>> Entering PowerOfTwoOrNot()");
    }

    /**
     * Checks whether given number is power of two or not.
     *
     * @param number the number to check
     * @return {@code true} if given number is power of two, otherwise
     * {@code false}
     */
    public static boolean checkIfPowerOfTwoOrNot(final int number) {
		log.debug(">>> Entering checkIfPowerOfTwoOrNot(number={})", number);
		log.debug("<<< Exiting checkIfPowerOfTwoOrNot(number={})", number);
        return number != 0 && ((number & (number - 1)) == 0);
    }
}
