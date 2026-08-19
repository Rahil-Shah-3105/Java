package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FindMinRecursion {
private static final Logger log = LoggerFactory.getLogger(FindMinRecursion.class);

    private FindMinRecursion() {
	log.debug(">>> Entering FindMinRecursion()");
    }

    /**
     * Get min of an array using divide and conquer algorithm
     *
     * @param array contains elements
     * @param low the index of the first element
     * @param high the index of the last element
     * @return min of {@code array}
     */

    public static int min(final int[] array, final int low, final int high) {
		log.debug(">>> Entering min(array={},low={},high={})", array, low, high);
        if (array.length == 0) {
			log.warn("Throwing IllegalArgumentException from min(array={},low={},high={})", array, low, high);
            throw new IllegalArgumentException("array must be non-empty.");
        }
        if (low == high) {
            return array[low]; // or array[high]
        }

        int mid = (low + high) >>> 1;
		log.debug("min(array={},low={},high={}): mid → {}", array, low, high, mid);

        int leftMin = min(array, low, mid); // get min in [low, mid]
		log.debug("min(array={},low={},high={}): leftMin → {}", array, low, high, leftMin);
        int rightMin = min(array, mid + 1, high); // get min in [mid+1, high]
		log.debug("min(array={},low={},high={}): rightMin → {}", array, low, high, rightMin);

		log.debug("<<< Exiting min(array={},low={},high={})", array, low, high);
        return Math.min(leftMin, rightMin);
    }

    /**
     * Get min of an array using recursion algorithm
     *
     * @param array contains elements
     * @return min value of {@code array}
     */
    public static int min(final int[] array) {
        return min(array, 0, array.length - 1);
    }
}
