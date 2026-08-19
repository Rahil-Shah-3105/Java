package com.thealgorithms.bitmanipulation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class provides a method to detect if two integers
 * differ by exactly one bit flip.
 *
 * Example:
private static final Logger log = LoggerFactory.getLogger(OneBitDifference.class);
 * 1 (0001) and 2 (0010) differ by exactly one bit flip.
 * 7 (0111) and 3 (0011) differ by exactly one bit flip.
 *
 * @author Hardvan
 */
public final class OneBitDifference {
    private OneBitDifference() {
	log.debug(">>> Entering OneBitDifference()");
    }

    /**
     * Checks if two integers differ by exactly one bit.
     *
     * @param x the first integer
     * @param y the second integer
     * @return true if x and y differ by exactly one bit, false otherwise
     */
    public static boolean differByOneBit(int x, int y) {
		log.debug(">>> Entering differByOneBit(x={},y={})", x, y);
        if (x == y) {
            return false;
        }

        int xor = x ^ y;
		log.debug("<<< Exiting differByOneBit(x={},y={})", x, y);
        return (xor & (xor - 1)) == 0;
    }
}
