package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This program calculates the sum of the first n odd numbers.
 *
 * https://www.cuemath.com/algebra/sum-of-odd-numbers/
 */

public final class SumOfOddNumbers {
	private static final Logger log = LoggerFactory.getLogger(SumOfOddNumbers.class);
    private SumOfOddNumbers() {
	log.debug(">>> Entering SumOfOddNumbers()");
    }

    /**
     * Calculate sum of the first n odd numbers
     *
     * @param n the number of odd numbers to sum
     * @return sum of the first n odd numbers
     */
    public static int sumOfFirstNOddNumbers(final int n) {
		log.debug(">>> Entering sumOfFirstNOddNumbers(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from sumOfFirstNOddNumbers(n={})", n);
		log.debug("<<< Exiting sumOfFirstNOddNumbers(n={})", n);
            throw new IllegalArgumentException("n must be non-negative.");
        }
        return n * n;
    }
}
