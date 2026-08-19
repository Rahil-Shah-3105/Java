package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FindMax {
	private static final Logger log = LoggerFactory.getLogger(FindMax.class);
    private FindMax() {
	log.debug(">>> Entering FindMax()");
    }

    /**
     * @brief finds the maximum value stored in the input array
     *
     * @param array the input array
     * @exception IllegalArgumentException input array is empty
     * @return the maximum value stored in the input array
     */
    public static int findMax(final int[] array) {
		log.debug(">>> Entering findMax(array={})", array);
        int n = array.length;
        if (n == 0) {
			log.warn("Throwing IllegalArgumentException from findMax(array={})", array);
            throw new IllegalArgumentException("Array must be non-empty.");
        }
        int max = array[0];
		log.debug("findMax(array={}): max → {}", array, max);
        for (int i = 1; i < n; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
		log.debug("<<< Exiting findMax(array={})", array);
        return max;
    }
}
