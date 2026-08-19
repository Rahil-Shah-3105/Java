package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CountChar {
	private static final Logger log = LoggerFactory.getLogger(CountChar.class);
    private CountChar() {
	log.debug(">>> Entering CountChar()");
    }

    /**
     * Counts the number of non-whitespace characters in the given string.
     *
     * @param str the input string to count the characters in
     * @return the number of non-whitespace characters in the specified string;
     *         returns 0 if the input string is null
     */
    public static int countCharacters(String str) {
		log.debug(">>> Entering countCharacters(str={})", str);
        if (str == null) {
		log.debug("<<< Exiting countCharacters(str={})", str);
            return 0;
        }
        return str.replaceAll("\\s", "").length();
    }
}
