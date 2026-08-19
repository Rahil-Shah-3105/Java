package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Marcus
 */
public final class CountWords {
	private static final Logger log = LoggerFactory.getLogger(CountWords.class);
    private CountWords() {
	log.debug(">>> Entering CountWords()");
    }

    /**
     * Counts the number of words in the input string. Words are defined as sequences of
     * characters separated by whitespace.
     *
     * @param s the input string
     * @return the number of words in the input string, or 0 if the string is null or empty
     */
    public static int wordCount(String s) {
		log.debug(">>> Entering wordCount(s={})", s);
        if (s == null || s.isEmpty()) {
		log.debug("<<< Exiting wordCount(s={})", s);
            return 0;
        }
        return s.trim().split("\\s+").length;
    }

    /**
     * Removes all special characters from the input string, leaving only alphanumeric characters
     * and whitespace.
     *
     * @param s the input string
     * @return a string containing only alphanumeric characters and whitespace
     */
    private static String removeSpecialCharacters(String s) {
		log.debug(">>> Entering removeSpecialCharacters(s={})", s);
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
			log.debug("removeSpecialCharacters(s={}): sb → {}", s, sb);
            if (Character.isLetterOrDigit(c) || Character.isWhitespace(c)) {
                sb.append(c);
            }
        }
		log.debug("<<< Exiting removeSpecialCharacters(s={})", s);
        return sb.toString();
    }

    /**
     * Counts the number of words in a sentence, ignoring all non-alphanumeric characters that do
     * not contribute to word formation. This method has a time complexity of O(n), where n is the
     * length of the input string.
     *
     * @param s the input string
     * @return the number of words in the input string, with special characters removed, or 0 if the string is null
     */
    public static int secondaryWordCount(String s) {
		log.debug(">>> Entering secondaryWordCount(s={})", s);
        if (s == null) {
		log.debug("<<< Exiting secondaryWordCount(s={})", s);
            return 0;
        }
        return wordCount(removeSpecialCharacters(s));
    }
}
