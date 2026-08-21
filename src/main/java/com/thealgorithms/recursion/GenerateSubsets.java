package com.thealgorithms.recursion;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class to generate all subsets (power set) of a given string using recursion.
 *
 * <p>For example, the string "ab" will produce: ["ab", "a", "b", ""]
 */
public final class GenerateSubsets {
private static final Logger log = LoggerFactory.getLogger(GenerateSubsets.class);

    private GenerateSubsets() {
	log.debug(">>> Entering GenerateSubsets()");
    }

    /**
     * Generates all subsets (power set) of the given string using recursion.
     *
     * @param str the input string to generate subsets for
     * @return a list of all subsets of the input string
     */
    public static List<String> subsetRecursion(String str) {
		log.debug(">>> Entering subsetRecursion(str={})", str);
		log.debug("<<< Exiting subsetRecursion(str={})", str);
        return generateSubsets("", str);
    }

    /**
     * Recursive helper method to generate subsets by including or excluding characters.
     *
     * @param current the current prefix being built
     * @param remaining the remaining string to process
     * @return list of subsets formed from current and remaining
     */
    private static List<String> generateSubsets(String current, String remaining) {
		log.debug(">>> Entering generateSubsets(current={},remaining={})", current, remaining);
        if (remaining.isEmpty()) {
            List<String> result = new ArrayList<>();
			log.debug("generateSubsets(current={},remaining={}): result → {}", current, remaining, result);
            result.add(current);
            return result;
        }

        char ch = remaining.charAt(0);
		log.debug("generateSubsets(current={},remaining={}): ch → {}", current, remaining, ch);
        String next = remaining.substring(1);
		log.debug("generateSubsets(current={},remaining={}): next → {}", current, remaining, next);

        // Include the character
        List<String> withChar = generateSubsets(current + ch, next);
		log.debug("generateSubsets(current={},remaining={}): withChar → {}", current, remaining, withChar);

        // Exclude the character
        List<String> withoutChar = generateSubsets(current, next);
		log.debug("generateSubsets(current={},remaining={}): withoutChar → {}", current, remaining, withoutChar);

        withChar.addAll(withoutChar);
		log.debug("<<< Exiting generateSubsets(current={},remaining={})", current, remaining);
        return withChar;
    }
}
