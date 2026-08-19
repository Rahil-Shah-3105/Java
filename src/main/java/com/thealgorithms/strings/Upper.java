package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Upper {
	private static final Logger log = LoggerFactory.getLogger(Upper.class);
    private Upper() {
	log.debug(">>> Entering Upper()");
    }

    /**
     * Driver Code
     */
    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        String[] strings = {"ABC", "ABC123", "abcABC", "abc123ABC"};
        for (String s : strings) {
            assert toUpperCase(s).equals(s.toUpperCase());
        }
		log.debug("<<< Exiting main(args={})", args);
    }

    /**
     * Converts all the characters in this {@code String} to upper case.
     *
     * @param s the string to convert
     * @return the {@code String}, converted to uppercase.
     */
    public static String toUpperCase(String s) {
		log.debug(">>> Entering toUpperCase(s={})", s);
        if (s == null) {
			log.warn("Throwing IllegalArgumentException from toUpperCase(s={})", s);
            throw new IllegalArgumentException("Input string cannot be null");
        }
        if (s.isEmpty()) {
            return s;
        }

        StringBuilder result = new StringBuilder(s.length());
		log.debug("toUpperCase(s={}): result → {}", s, result);

        for (int i = 0; i < s.length(); ++i) {
            char currentChar = s.charAt(i);
			log.debug("toUpperCase(s={}): currentChar → {}", s, currentChar);
            if (Character.isLowerCase(currentChar)) {
                result.append(Character.toUpperCase(currentChar));
            } else {
                result.append(currentChar);
            }
        }
		log.debug("<<< Exiting toUpperCase(s={})", s);
        return result.toString();
    }
}
