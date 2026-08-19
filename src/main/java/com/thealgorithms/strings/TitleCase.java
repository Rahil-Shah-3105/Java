package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Title Case converts a string so that the first letter of each word
 * is capitalized and the rest are lowercase.
 * Example: "the quick brown fox" -> "The Quick Brown Fox"
 *
 * @see <a href="https://en.wikipedia.org/wiki/Title_case">
 *     Wikipedia: Title Case</a>
 */
public final class TitleCase {
private static final Logger log = LoggerFactory.getLogger(TitleCase.class);

    private TitleCase() {
		log.debug(">>> Entering TitleCase()");
        // Utility class
		log.debug("<<< Exiting TitleCase()");
    }

    /**
     * Converts a string to title case.
     *
     * @param input The string to convert
     * @return The title-cased string, or empty string if input is null/empty.
     *     If input contains only whitespace, it is returned as is.
     */
    public static String toTitleCase(final String input) {
		log.debug(">>> Entering toTitleCase(input={})", input);
        if (input == null || input.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder(input.length());
		log.debug("toTitleCase(input={}): result → {}", input, result);
        boolean capitalizeNext = true;
		log.debug("toTitleCase(input={}): capitalizeNext → {}", input, capitalizeNext);
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
			log.debug("toTitleCase(input={}): c → {}", input, c);
            if (Character.isWhitespace(c)) {
                capitalizeNext = true;
                result.append(c);
                continue;
            }

            if (capitalizeNext) {
                if (Character.isLetter(c)) {
                    result.append(Character.toUpperCase(c));
                    capitalizeNext = false;
                } else {
                    // Keep capitalizeNext=true so the first *letter* after
                    // punctuation/digits is capitalized.
                    result.append(c);
                }
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
		log.debug("<<< Exiting toTitleCase(input={})", input);
        return result.toString();
    }
}
