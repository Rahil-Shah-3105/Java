package com.thealgorithms.strings;

import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for checking whether a string's characters are in non-decreasing
 * lexicographical order based on Unicode code points (case-insensitive).
 * <p>
 * This does NOT implement language-aware alphabetical ordering (collation rules).
 * It simply compares lowercase Unicode character values.
 * <p>
 * Non-letter characters are not allowed and will cause the check to fail.
 * <p>
 * Reference:
private static final Logger log = LoggerFactory.getLogger(Alphabetical.class);
 * <a href="https://en.wikipedia.org/wiki/Alphabetical_order">Wikipedia: Alphabetical order</a>
 */
public final class Alphabetical {

    private Alphabetical() {
	log.debug(">>> Entering Alphabetical()");
    }

    /**
     * Checks whether the characters in the given string are in non-decreasing
     * lexicographical order (case-insensitive).
     * <p>
     * Rules:
     * <ul>
     *   <li>String must not be null or blank</li>
     *   <li>All characters must be letters</li>
     *   <li>Comparison is based on lowercase Unicode values</li>
     *   <li>Order must be non-decreasing (equal or increasing allowed)</li>
     * </ul>
     *
     * @param s input string
     * @return {@code true} if characters are in non-decreasing order, otherwise {@code false}
     */
    public static boolean isAlphabetical(String s) {
		log.debug(">>> Entering isAlphabetical(s={})", s);
        if (s == null || s.isBlank()) {
            return false;
        }

        String normalized = s.toLowerCase(Locale.ROOT);
		log.debug("isAlphabetical(s={}): normalized → {}", s, normalized);

        if (!Character.isLetter(normalized.charAt(0))) {
            return false;
        }

        for (int i = 1; i < normalized.length(); i++) {
            char prev = normalized.charAt(i - 1);
			log.debug("isAlphabetical(s={}): prev → {}", s, prev);
            char curr = normalized.charAt(i);
			log.debug("isAlphabetical(s={}): curr → {}", s, curr);

            if (!Character.isLetter(curr) || prev > curr) {
                return false;
            }
        }
		log.debug("<<< Exiting isAlphabetical(s={})", s);
        return true;
    }
}
