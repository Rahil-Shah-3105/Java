package com.thealgorithms.bitmanipulation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class to find the single non-duplicate element from an array
 * where all other elements appear twice.
 * <p>
 * The algorithm runs in O(n) time complexity and O(1) space complexity
 * using bitwise XOR.
 * </p>
 *
 * @author <a href="http://github.com/tuhinm2002">Tuhin M</a>
 */
public final class SingleElement {
private static final Logger log = LoggerFactory.getLogger(SingleElement.class);

    /**
     * Private constructor to prevent instantiation of this utility class.
     * Throws an UnsupportedOperationException if attempted.
     */
    private SingleElement() {
		log.debug(">>> Entering SingleElement()");
		log.debug("<<< Exiting SingleElement()");
        throw new UnsupportedOperationException("Utility Class");
    }

    /**
     * Finds the single non-duplicate element in an array where every other
     * element appears exactly twice. Uses bitwise XOR to achieve O(n) time
     * complexity and O(1) space complexity.
     *
     * @param arr the input array containing integers where every element
     *            except one appears exactly twice
     * @return the single non-duplicate element
     */
    public static int findSingleElement(int[] arr) {
		log.debug(">>> Entering findSingleElement(arr={})", arr);
        int ele = 0;
        for (int i = 0; i < arr.length; i++) {
            ele ^= arr[i];
        }
		log.debug("<<< Exiting findSingleElement(arr={})", arr);
        return ele;
    }
}
