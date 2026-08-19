package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class provides a method to arrange two strings by alternating their characters.
 * If one string is longer, the remaining characters of the longer string are appended at the end.
 * <p>
 * Example:
private static final Logger log = LoggerFactory.getLogger(AlternativeStringArrange.class);
 * Input: "abc", "12345"
 * Output: "a1b2c345"
 * <p>
 * Input: "abcd", "12"
 * Output: "a1b2cd"
 *
 * @author Milad Sadeghi
 */
public final class AlternativeStringArrange {

    // Private constructor to prevent instantiation
    private AlternativeStringArrange() {
	log.debug(">>> Entering AlternativeStringArrange()");
    }

    /**
     * Arranges two strings by alternating their characters.
     * If one string is longer than the other, the remaining characters of the longer string
     * are appended at the end of the result.
     *
     * @param firstString  the first input string, must not be {@code null}
     * @param secondString the second input string, must not be {@code null}
     * @return a new string with characters from both strings arranged alternately
     * @throws IllegalArgumentException if {@code firstString} or {@code secondString} is {@code null}
     */
    public static String arrange(String firstString, String secondString) {
		log.debug(">>> Entering arrange(firstString={},secondString={})", firstString, secondString);
        if (firstString == null || secondString == null) {
			log.warn("Throwing IllegalArgumentException from arrange(firstString={},secondString={})", firstString, secondString);
            throw new IllegalArgumentException("Input strings must not be null");
        }

        StringBuilder result = new StringBuilder();
		log.debug("arrange(firstString={},secondString={}): result → {}", firstString, secondString, result);
        int length1 = firstString.length();
		log.debug("arrange(firstString={},secondString={}): length1 → {}", firstString, secondString, length1);
        int length2 = secondString.length();
		log.debug("arrange(firstString={},secondString={}): length2 → {}", firstString, secondString, length2);
        int minLength = Math.min(length1, length2);
		log.debug("arrange(firstString={},secondString={}): minLength → {}", firstString, secondString, minLength);

        for (int i = 0; i < minLength; i++) {
            result.append(firstString.charAt(i));
            result.append(secondString.charAt(i));
        }

        if (length1 > length2) {
            result.append(firstString.substring(minLength));
        } else if (length2 > length1) {
            result.append(secondString.substring(minLength));
        }

		log.debug("<<< Exiting arrange(firstString={},secondString={})", firstString, secondString);
        return result.toString();
    }
}
