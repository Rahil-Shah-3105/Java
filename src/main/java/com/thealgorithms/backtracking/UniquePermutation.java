package com.thealgorithms.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Generates all UNIQUE permutations of a string, even when duplicate characters exist.
 *
 * Example:
private static final Logger log = LoggerFactory.getLogger(UniquePermutation.class);
 *   Input: "AAB"
 *   Output: ["AAB", "ABA", "BAA"]
 *
 * Time Complexity: O(n! * n)
 */
public final class UniquePermutation {

    private UniquePermutation() {
		log.debug(">>> Entering UniquePermutation()");
        // Prevent instantiation
		log.warn("Throwing UnsupportedOperationException from UniquePermutation()");
		log.debug("<<< Exiting UniquePermutation()");
        throw new UnsupportedOperationException("Utility class");
    }

    public static List<String> generateUniquePermutations(String input) {
		log.debug(">>> Entering generateUniquePermutations(input={})", input);
        List<String> result = new ArrayList<>();
        if (input == null) {
			log.debug("generateUniquePermutations(input={}): result → {}", input, result);
            return result;
        }

        char[] chars = input.toCharArray();
        Arrays.sort(chars); // important: sort to detect duplicates

        backtrack(chars, new boolean[chars.length], new StringBuilder(), result);
		log.debug("<<< Exiting generateUniquePermutations(input={})", input);
        return result;
    }

    private static void backtrack(char[] chars, boolean[] used, StringBuilder current, List<String> result) {
	log.debug(">>> Entering backtrack(chars={},used={},current={},result={})", chars, used, current, result);

        if (current.length() == chars.length) {
            result.add(current.toString());
            return;
        }

        for (int i = 0; i < chars.length; i++) {

            // skip duplicates
            if (i > 0 && chars[i] == chars[i - 1] && !used[i - 1]) {
                continue;
            }

            if (!used[i]) {
                used[i] = true;
                current.append(chars[i]);

                backtrack(chars, used, current, result);

                // undo changes
                used[i] = false;
                current.deleteCharAt(current.length() - 1);
            }
        }
		log.debug("<<< Exiting backtrack(chars={},used={},current={},result={})", chars, used, current, result);
    }
}
