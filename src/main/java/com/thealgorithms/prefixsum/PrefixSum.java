package com.thealgorithms.prefixsum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A class that implements the Prefix Sum algorithm.
 *
 * <p>Prefix Sum is a technique used to preprocess an array such that
 * range sum queries can be answered in O(1) time.
 * The preprocessing step takes O(N) time.
 *
 * <p>This implementation uses a long array for the prefix sums to prevent
 * integer overflow when the sum of elements exceeds Integer.MAX_VALUE.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Prefix_sum">Prefix Sum (Wikipedia)</a>
 * @author Chahat Sandhu, <a href="https://github.com/singhc7">singhc7</a>
 */
public class PrefixSum {
private static final Logger log = LoggerFactory.getLogger(PrefixSum.class);

    private final long[] prefixSums;

    /**
     * Constructor to preprocess the input array.
     *
     * @param array The input integer array.
     * @throws IllegalArgumentException if the array is null.
     */
    public PrefixSum(int[] array) {
		log.debug(">>> Entering PrefixSum(array={})", array);
        if (array == null) {
			log.warn("Throwing IllegalArgumentException from PrefixSum(array={})", array);
            throw new IllegalArgumentException("Input array cannot be null");
        }
        this.prefixSums = new long[array.length + 1];
        this.prefixSums[0] = 0;
		log.debug("PrefixSum(array={}): this.prefixSums → {}", array, this.prefixSums);

        for (int i = 0; i < array.length; i++) {
            // Automatically promotes int to long during addition
            this.prefixSums[i + 1] = this.prefixSums[i] + array[i];
        }
		log.debug("<<< Exiting PrefixSum(array={})", array);
    }

    /**
     * Calculates the sum of elements in the range [left, right].
     * Indices are 0-based.
     *
     * @param left  The starting index (inclusive).
     * @param right The ending index (inclusive).
     * @return The sum of elements from index left to right as a long.
     * @throws IndexOutOfBoundsException if indices are out of valid range.
     */
    public long sumRange(int left, int right) {
		log.debug(">>> Entering sumRange(left={},right={})", left, right);
        if (left < 0 || right >= prefixSums.length - 1 || left > right) {
			log.warn("Throwing IndexOutOfBoundsException from sumRange(left={},right={})", left, right);
		log.debug("<<< Exiting sumRange(left={},right={})", left, right);
            throw new IndexOutOfBoundsException("Invalid range indices");
        }
        return prefixSums[right + 1] - prefixSums[left];
    }
}
