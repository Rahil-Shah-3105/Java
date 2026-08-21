package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Removes characters affected by '*' in a string.
 * Each '*' deletes the closest non-star character to its left.
 *
 * Example:
private static final Logger log = LoggerFactory.getLogger(RemoveStars.class);
 * Input: leet**cod*e
 * Output: lecoe
 */

public final class RemoveStars {

    private RemoveStars() {
    }

    public static String removeStars(String s) {
        StringBuilder result = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (c == '*') {
                if (result.length() > 0) {
                    result.deleteCharAt(result.length() - 1);
                }
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
