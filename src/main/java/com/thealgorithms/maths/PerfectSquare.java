package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * https://en.wikipedia.org/wiki/Perfect_square
 */
public final class PerfectSquare {
	private static final Logger log = LoggerFactory.getLogger(PerfectSquare.class);
    private PerfectSquare() {
	log.debug(">>> Entering PerfectSquare()");
    }

    /**
     * Check if a number is perfect square number
     *
     * @param number the number to be checked
     * @return <tt>true</tt> if {@code number} is perfect square, otherwise
     * <tt>false</tt>
     */
    public static boolean isPerfectSquare(final int number) {
		log.debug(">>> Entering isPerfectSquare(number={})", number);
        if (number < 0) {
            return false;
        }
        final int sqrt = (int) Math.sqrt(number);
		log.debug("isPerfectSquare(number={}): sqrt → {}", number, sqrt);
		log.debug("<<< Exiting isPerfectSquare(number={})", number);
        return sqrt * sqrt == number;
    }

    /**
     * Check if a number is perfect square or not
     *
     * @param number number to be checked
     * @return {@code true} if {@code number} is perfect square, otherwise
     * {@code false}
     */
    public static boolean isPerfectSquareUsingPow(long number) {
		log.debug(">>> Entering isPerfectSquareUsingPow(number={})", number);
        if (number < 0) {
            return false;
        }
        long a = (long) Math.pow(number, 1.0 / 2);
		log.debug("isPerfectSquareUsingPow(number={}): a → {}", number, a);
		log.debug("<<< Exiting isPerfectSquareUsingPow(number={})", number);
        return a * a == number;
    }
}
