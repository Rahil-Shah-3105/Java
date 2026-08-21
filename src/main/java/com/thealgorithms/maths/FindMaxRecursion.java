package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FindMaxRecursion {
private static final Logger log = LoggerFactory.getLogger(FindMaxRecursion.class);

    private FindMaxRecursion() {
	log.debug(">>> Entering FindMaxRecursion()");
    }
    /**
     * Get max of an array using divide and conquer algorithm
     *
     * @param array contains elements
     * @param low the index of the first element
     * @param high the index of the last element
     * @return max of {@code array}
     */
    public static int max(final int[] array, final int low, final int high) {
		log.debug(">>> Entering max(array={},low={},high={})", array, low, high);
        if (array.length == 0) {
			log.warn("Throwing IllegalArgumentException from max(array={},low={},high={})", array, low, high);
            throw new IllegalArgumentException("Array must be non-empty.");
        }
        if (low == high) {
            return array[low]; // or array[high]
        }

        int mid = (low + high) >>> 1;
		log.debug("max(array={},low={},high={}): mid → {}", array, low, high, mid);

        int leftMax = max(array, low, mid); // get max in [low, mid]
		log.debug("max(array={},low={},high={}): leftMax → {}", array, low, high, leftMax);
        int rightMax = max(array, mid + 1, high); // get max in [mid+1, high]
		log.debug("max(array={},low={},high={}): rightMax → {}", array, low, high, rightMax);

		log.debug("<<< Exiting max(array={},low={},high={})", array, low, high);
        return Math.max(leftMax, rightMax);
    }

    /**
     * Get max of an array using recursion algorithm
     *
     * @param array contains elements
     * @return max value of {@code array}
     */
    public static int max(final int[] array) {
        return max(array, 0, array.length - 1);
    }
}
