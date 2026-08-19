package com.thealgorithms.dynamicprogramming;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * Author: Janmesh Singh
 * Github: https://github.com/janmeshjs

 * Problem Statement: To determine if the pattern matches the text.
 * The pattern can include two special wildcard characters:
private static final Logger log = LoggerFactory.getLogger(WildcardMatching.class);
 *       ' ? ': Matches any single character.
 *       ' * ': Matches zero or more of any character sequence.
 *
 * Use DP to return True if the pattern matches the entire text and False otherwise
 *
 */
public final class WildcardMatching {
    private WildcardMatching() {
	log.debug(">>> Entering WildcardMatching()");
    }

    public static boolean isMatch(String text, String pattern) {
		log.debug(">>> Entering isMatch(text={},pattern={})", text, pattern);
        int m = text.length();
        int n = pattern.length();
		log.debug("isMatch(text={},pattern={}): n → {}", text, pattern, n);
		log.debug("isMatch(text={},pattern={}): m → {}", text, pattern, m);

        // Create a DP table to store intermediate results
        boolean[][] dp = new boolean[m + 1][n + 1];

        // Base case: an empty pattern matches an empty text
        dp[0][0] = true;

        // Handle patterns starting with '*'
        for (int j = 1; j <= n; j++) {
            if (pattern.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 1];
            }
        }

        // Fill the DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char textChar = text.charAt(i - 1);
				log.debug("isMatch(text={},pattern={}): textChar → {}", text, pattern, textChar);
                char patternChar = pattern.charAt(j - 1);
				log.debug("isMatch(text={},pattern={}): patternChar → {}", text, pattern, patternChar);

                if (patternChar == textChar || patternChar == '?') {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (patternChar == '*') {
                    // '*' can match zero or more characters
                    dp[i][j] = dp[i - 1][j] || dp[i][j - 1];
                } else {
                    dp[i][j] = false;
                }
            }
        }
        // The result is in the bottom-right cell of the DP table
		log.debug("<<< Exiting isMatch(text={},pattern={})", text, pattern);
        return dp[m][n];
    }
}
