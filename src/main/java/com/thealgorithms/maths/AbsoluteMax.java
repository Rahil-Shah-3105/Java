package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AbsoluteMax {
	private static final Logger log = LoggerFactory.getLogger(AbsoluteMax.class);
    private AbsoluteMax() {
	log.debug(">>> Entering AbsoluteMax()");
    }

    /**
     * Finds the absolute maximum value among the given numbers.
     *
     * @param numbers The numbers to compare.
     * @return The absolute maximum value.
     * @throws IllegalArgumentException If the input array is empty or null.
     */
    public static int getMaxValue(int... numbers) {
		log.debug(">>> Entering getMaxValue(numbers={})", numbers);
        if (numbers == null || numbers.length == 0) {
			log.warn("Throwing IllegalArgumentException from getMaxValue(numbers={})", numbers);
            throw new IllegalArgumentException("Numbers array cannot be empty or null");
        }
        int absMax = numbers[0];
		log.debug("getMaxValue(numbers={}): absMax → {}", numbers, absMax);
        for (int i = 1; i < numbers.length; i++) {
            if (Math.abs(numbers[i]) > Math.abs(absMax) || (Math.abs(numbers[i]) == Math.abs(absMax) && numbers[i] > absMax)) {
                absMax = numbers[i];
            }
        }
		log.debug("<<< Exiting getMaxValue(numbers={})", numbers);
        return absMax;
    }
}
