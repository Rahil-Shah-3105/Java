package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Wikipedia: https://en.wikipedia.org/wiki/Longest_palindromic_substring#Manacher's_algorithm
 */
public final class Manacher {
private static final Logger log = LoggerFactory.getLogger(Manacher.class);

    private Manacher() {
	log.debug(">>> Entering Manacher()");
    }

    /**
     * Finds the longest palindromic substring using Manacher's Algorithm
     *
     * @param s The input string
     * @return The longest palindromic substring in {@code s}
     */
    public static String longestPalindrome(String s) {
		log.debug(">>> Entering longestPalindrome(s={})", s);
        final String processedString = preprocess(s);
        int[] palindromeLengths = new int[processedString.length()];
		log.debug("longestPalindrome(s={}): processedString → {}", s, processedString);
        int center = 0;
		log.debug("longestPalindrome(s={}): center → {}", s, center);
        int rightBoundary = 0;
		log.debug("longestPalindrome(s={}): rightBoundary → {}", s, rightBoundary);
        int maxLen = 0;
		log.debug("longestPalindrome(s={}): maxLen → {}", s, maxLen);
        int centerIndex = 0;
		log.debug("longestPalindrome(s={}): centerIndex → {}", s, centerIndex);

        for (int i = 1; i < processedString.length() - 1; i++) {
            int mirror = 2 * center - i;

            if (i < rightBoundary) {
                palindromeLengths[i] = Math.min(rightBoundary - i, palindromeLengths[mirror]);
            }

            while (processedString.charAt(i + 1 + palindromeLengths[i]) == processedString.charAt(i - 1 - palindromeLengths[i])) {
                palindromeLengths[i]++;
            }

            if (i + palindromeLengths[i] > rightBoundary) {
                center = i;
                rightBoundary = i + palindromeLengths[i];
            }

            if (palindromeLengths[i] > maxLen) {
                maxLen = palindromeLengths[i];
                centerIndex = i;
            }
        }

        final int start = (centerIndex - maxLen) / 2;
		log.debug("<<< Exiting longestPalindrome(s={})", s);
        return s.substring(start, start + maxLen);
    }

    /**
     * Preprocesses the input string by inserting a special character ('#') between each character
     * and adding '^' at the start and '$' at the end to avoid boundary conditions.
     *
     * @param s The original string
     * @return The preprocessed string with additional characters
     */
    private static String preprocess(String s) {
		log.debug(">>> Entering preprocess(s={})", s);
        if (s.isEmpty()) {
            return "^$";
        }
        StringBuilder sb = new StringBuilder("^");
		log.debug("preprocess(s={}): sb → {}", s, sb);
        for (char c : s.toCharArray()) {
            sb.append('#').append(c);
        }
        sb.append("#$");
		log.debug("<<< Exiting preprocess(s={})", s);
        return sb.toString();
    }
}
