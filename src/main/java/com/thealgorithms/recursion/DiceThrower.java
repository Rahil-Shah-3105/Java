package com.thealgorithms.recursion;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * DiceThrower - Generates all possible dice roll combinations that sum to a target
 *
 * This algorithm uses recursive backtracking to find all combinations of dice rolls
 * (faces 1-6) that sum to a given target value.
 *
 * Example: If target = 4, possible combinations include:
private static final Logger log = LoggerFactory.getLogger(DiceThrower.class);
 * - "1111" (1+1+1+1 = 4)
 * - "13" (1+3 = 4)
 * - "22" (2+2 = 4)
 * - "4" (4 = 4)
 *
 * @author BEASTSHRIRAM
 * @see <a href="https://en.wikipedia.org/wiki/Backtracking">Backtracking Algorithm</a>
 */
public final class DiceThrower {

    private DiceThrower() {
		log.debug(">>> Entering DiceThrower()");
        // Utility class
		log.debug("<<< Exiting DiceThrower()");
    }

    /**
     * Returns all possible dice roll combinations that sum to the target
     *
     * @param target the target sum to achieve with dice rolls
     * @return list of all possible combinations as strings
     */
    public static List<String> getDiceCombinations(int target) {
		log.debug(">>> Entering getDiceCombinations(target={})", target);
        if (target < 0) {
			log.warn("Throwing IllegalArgumentException from getDiceCombinations(target={})", target);
		log.debug("<<< Exiting getDiceCombinations(target={})", target);
            throw new IllegalArgumentException("Target must be non-negative");
        }
        return generateCombinations("", target);
    }

    /**
     * Prints all possible dice roll combinations that sum to the target
     *
     * @param target the target sum to achieve with dice rolls
     */
    public static void printDiceCombinations(int target) {
		log.debug(">>> Entering printDiceCombinations(target={})", target);
        if (target < 0) {
			log.warn("Throwing IllegalArgumentException from printDiceCombinations(target={})", target);
            throw new IllegalArgumentException("Target must be non-negative");
        }
        printCombinations("", target);
		log.debug("<<< Exiting printDiceCombinations(target={})", target);
    }

    /**
     * Recursive helper method to generate all combinations
     *
     * @param current the current combination being built
     * @param remaining the remaining sum needed
     * @return list of all combinations from this state
     */
    private static List<String> generateCombinations(String current, int remaining) {
		log.debug(">>> Entering generateCombinations(current={},remaining={})", current, remaining);
        List<String> combinations = new ArrayList<>();

		log.debug("generateCombinations(current={},remaining={}): combinations → {}", current, remaining, combinations);
        // Base case: if remaining sum is 0, we found a valid combination
        if (remaining == 0) {
            combinations.add(current);
            return combinations;
        }

        // Try all possible dice faces (1-6), but not more than remaining sum
        for (int face = 1; face <= 6 && face <= remaining; face++) {
            List<String> subCombinations = generateCombinations(current + face, remaining - face);
			log.debug("generateCombinations(current={},remaining={}): subCombinations → {}", current, remaining, subCombinations);
            combinations.addAll(subCombinations);
        }

		log.debug("<<< Exiting generateCombinations(current={},remaining={})", current, remaining);
        return combinations;
    }

    /**
     * Recursive helper method to print all combinations
     *
     * @param current the current combination being built
     * @param remaining the remaining sum needed
     */
    private static void printCombinations(String current, int remaining) {
		log.debug(">>> Entering printCombinations(current={},remaining={})", current, remaining);
        // Base case: if remaining sum is 0, we found a valid combination
        if (remaining == 0) {
            System.out.println(current);
            return;
        }

        // Try all possible dice faces (1-6), but not more than remaining sum
        for (int face = 1; face <= 6 && face <= remaining; face++) {
            printCombinations(current + face, remaining - face);
        }
		log.debug("<<< Exiting printCombinations(current={},remaining={})", current, remaining);
    }

    /**
     * Demo method to show usage
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        int target = 4;

        System.out.println("All dice combinations that sum to " + target + ":");
        List<String> combinations = getDiceCombinations(target);
		log.debug("main(args={}): combinations → {}", args, combinations);

        for (String combination : combinations) {
            System.out.println(combination);
        }

        System.out.println("\nTotal combinations: " + combinations.size());
		log.debug("<<< Exiting main(args={})", args);
    }
}
