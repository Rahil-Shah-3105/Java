package com.thealgorithms.dynamicprogramming;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A utility class that contains the Sum of Subset problem solution using
 * recursion.
 *
 * The Sum of Subset problem determines whether a subset of elements from a
 * given array sums up to a specific target value.
 *
 * Wikipedia: https://en.wikipedia.org/wiki/Subset_sum_problem
 */
public final class SumOfSubset {
private static final Logger log = LoggerFactory.getLogger(SumOfSubset.class);

    private SumOfSubset() {
	log.debug(">>> Entering SumOfSubset()");
    }

    /**
     * Determines if there exists a subset of elements in the array `arr` that
     * adds up to the given `key` value using recursion.
     *
     * @param arr The array of integers.
     * @param num The index of the current element being considered.
     * @param key The target sum we are trying to achieve.
     * @return true if a subset of `arr` adds up to `key`, false otherwise.
     *
     *         This is a recursive solution that checks for two possibilities at
     *         each step:
     *         1. Include the current element in the subset and check if the
     *         remaining elements can sum up to the remaining target.
     *         2. Exclude the current element and check if the remaining elements
     *         can sum up to the target without this element.
     */
    public static boolean subsetSum(int[] arr, int num, int key) {
		log.debug(">>> Entering subsetSum(arr={},num={},key={})", arr, num, key);
        if (key == 0) {
            return true;
        }
        if (num < 0 || key < 0) {
            return false;
        }

        boolean include = subsetSum(arr, num - 1, key - arr[num]);
		log.debug("subsetSum(arr={},num={},key={}): include → {}", arr, num, key, include);
        boolean exclude = subsetSum(arr, num - 1, key);
		log.debug("subsetSum(arr={},num={},key={}): exclude → {}", arr, num, key, exclude);
		log.debug("<<< Exiting subsetSum(arr={},num={},key={})", arr, num, key);
        return include || exclude;
    }
}
