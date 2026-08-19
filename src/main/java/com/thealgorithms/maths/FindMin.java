package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FindMin {
	private static final Logger log = LoggerFactory.getLogger(FindMin.class);
    private FindMin() {
	log.debug(">>> Entering FindMin()");
    }

    /**
     * @brief finds the minimum value stored in the input array
     *
     * @param array the input array
     * @exception IllegalArgumentException input array is empty
     * @return the mimum value stored in the input array
     */
    public static int findMin(final int[] array) {
		log.debug(">>> Entering findMin(array={})", array);
        if (array.length == 0) {
			log.warn("Throwing IllegalArgumentException from findMin(array={})", array);
            throw new IllegalArgumentException("Array must be non-empty.");
        }
        int min = array[0];
		log.debug("findMin(array={}): min → {}", array, min);
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
		log.debug("<<< Exiting findMin(array={})", array);
        return min;
    }
}
