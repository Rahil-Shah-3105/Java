package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Varun Upadhyay (https://github.com/varunu28)
 */
public final class RemoveDuplicateFromString {
	private static final Logger log = LoggerFactory.getLogger(RemoveDuplicateFromString.class);
    private RemoveDuplicateFromString() {
	log.debug(">>> Entering RemoveDuplicateFromString()");
    }

    /**
     * Removes duplicate characters from the given string.
     *
     * @param input The input string from which duplicate characters need to be removed.
     * @return A string containing only unique characters from the input, in their original order.
     */
    public static String removeDuplicate(String input) {
		log.debug(">>> Entering removeDuplicate(input={})", input);
        if (input == null || input.isEmpty()) {
            return input;
        }

        StringBuilder uniqueChars = new StringBuilder();
		log.debug("removeDuplicate(input={}): uniqueChars → {}", input, uniqueChars);
        for (char c : input.toCharArray()) {
            if (uniqueChars.indexOf(String.valueOf(c)) == -1) {
                uniqueChars.append(c); // Append character if it's not already in the StringBuilder
            }
        }

		log.debug("<<< Exiting removeDuplicate(input={})", input);
        return uniqueChars.toString();
    }
}
