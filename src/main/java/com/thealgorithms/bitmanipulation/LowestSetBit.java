package com.thealgorithms.bitmanipulation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Lowest Set Bit
 * @author Prayas Kumar (https://github.com/prayas7102)
 */

public final class LowestSetBit {
	private static final Logger log = LoggerFactory.getLogger(LowestSetBit.class);
    // Private constructor to hide the default public one
    private LowestSetBit() {
	log.debug(">>> Entering LowestSetBit()");
    }
    /**
     * Isolates the lowest set bit of the given number. For example, if n = 18
     * (binary: 10010), the result will be 2 (binary: 00010).
     *
     * @param n the number whose lowest set bit will be isolated
     * @return the isolated lowest set bit of n
     */
    public static int isolateLowestSetBit(int n) {
		log.debug(">>> Entering isolateLowestSetBit(n={})", n);
        // Isolate the lowest set bit using n & -n
		log.debug("<<< Exiting isolateLowestSetBit(n={})", n);
        return n & -n;
    }
    /**
     * Clears the lowest set bit of the given number.
     * For example, if n = 18 (binary: 10010), the result will be 16 (binary: 10000).
     *
     * @param n the number whose lowest set bit will be cleared
     * @return the number after clearing its lowest set bit
     */
    public static int clearLowestSetBit(int n) {
		log.debug(">>> Entering clearLowestSetBit(n={})", n);
        // Clear the lowest set bit using n & (n - 1)
		log.debug("<<< Exiting clearLowestSetBit(n={})", n);
        return n & (n - 1);
    }
}
