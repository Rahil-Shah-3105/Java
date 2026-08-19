package com.thealgorithms.backtracking;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class provides methods to find all combinations of integers from 0 to n-1
 * of a specified length k using backtracking.
 */
public final class ArrayCombination {
	private static final Logger log = LoggerFactory.getLogger(ArrayCombination.class);
    private ArrayCombination() {
	log.debug(">>> Entering ArrayCombination()");
    }

    /**
     * Generates all possible combinations of length k from the integers 0 to n-1.
     *
     * @param n The total number of elements (0 to n-1).
     * @param k The desired length of each combination.
     * @return A list containing all combinations of length k.
     * @throws IllegalArgumentException if n or k are negative, or if k is greater than n.
     */
    public static List<List<Integer>> combination(int n, int k) {
		log.debug(">>> Entering combination(n={},k={})", n, k);
        if (k < 0 || k > n) {
			log.warn("Throwing IllegalArgumentException from combination(n={},k={})", n, k);
            throw new IllegalArgumentException("Invalid input: 0 ≤ k ≤ n is required.");
        }

        List<List<Integer>> combinations = new ArrayList<>();
        combine(combinations, new ArrayList<>(), 0, n, k);
		log.debug("<<< Exiting combination(n={},k={})", n, k);
        return combinations;
    }

    /**
     * A helper method that uses backtracking to find combinations.
     *
     * @param combinations The list to store all valid combinations found.
     * @param current The current combination being built.
     * @param start The starting index for the current recursion.
     * @param n The total number of elements (0 to n-1).
     * @param k The desired length of each combination.
     */
    private static void combine(List<List<Integer>> combinations, List<Integer> current, int start, int n, int k) {
		log.debug(">>> Entering combine(combinations={},current={},start={},n={},k={})", combinations, current, start, n, k);
        // Base case: combination found
        if (current.size() == k) {
            combinations.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < n; i++) {
            current.add(i);
            combine(combinations, current, i + 1, n, k);
            current.removeLast(); // Backtrack
        }
		log.debug("<<< Exiting combine(combinations={},current={},start={},n={},k={})", combinations, current, start, n, k);
    }
}
