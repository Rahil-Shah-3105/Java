package com.thealgorithms.strings;

import java.util.Arrays;
import java.util.Collections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ReverseWordsInString {
private static final Logger log = LoggerFactory.getLogger(ReverseWordsInString.class);

    private ReverseWordsInString() {
	log.debug(">>> Entering ReverseWordsInString()");
    }

    /**
     * @brief Reverses words in the input string
     * @param s the input string
     * @return A string created by reversing the order of the words in {@code s}
     */
    public static String reverseWordsInString(final String s) {
		log.debug(">>> Entering reverseWordsInString(s={})", s);
        var words = s.trim().split("\\s+");
        Collections.reverse(Arrays.asList(words));
		log.debug("reverseWordsInString(s={}): words → {}", s, words);
		log.debug("<<< Exiting reverseWordsInString(s={})", s);
        return String.join(" ", words);
    }
}
