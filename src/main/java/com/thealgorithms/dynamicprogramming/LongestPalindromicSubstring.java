package com.thealgorithms.dynamicprogramming;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class for finding the longest palindromic substring within a given string.
 * <p>
 * A palindromic substring is a sequence of characters that reads the same backward as forward.
 * This class uses a dynamic programming approach to efficiently find the longest palindromic substring.
 *
 */
public final class LongestPalindromicSubstring {
	private static final Logger log = LoggerFactory.getLogger(LongestPalindromicSubstring.class);
    private LongestPalindromicSubstring() {
	log.debug(">>> Entering LongestPalindromicSubstring()");
    }

    public static String lps(String input) {
		log.debug(">>> Entering lps(input={})", input);
        if (input == null || input.isEmpty()) {
            return input;
        }
        boolean[][] arr = new boolean[input.length()][input.length()];
        int start = 0;
        int end = 0;
		log.debug("lps(input={}): end → {}", input, end);
        for (int g = 0; g < input.length(); g++) {
			log.debug("lps(input={}): g → {}", input, g);
            for (int i = 0, j = g; j < input.length(); i++, j++) {
                if (g == 0) {
                    arr[i][j] = true;
                } else if (g == 1) {
                    arr[i][j] = input.charAt(i) == input.charAt(j);
                } else {
                    arr[i][j] = input.charAt(i) == input.charAt(j) && arr[i + 1][j - 1];
                }

                if (arr[i][j]) {
                    start = i;
                    end = j;
                }
            }
        }
		log.debug("<<< Exiting lps(input={})", input);
        return input.substring(start, end + 1);
    }
}
