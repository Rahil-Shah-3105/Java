package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Lower {
	private static final Logger log = LoggerFactory.getLogger(Lower.class);
    private Lower() {
	log.debug(">>> Entering Lower()");
    }

    /**
     * Driver Code
     */
    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        String[] strings = {"ABC", "ABC123", "abcABC", "abc123ABC"};
        for (String s : strings) {
            assert toLowerCase(s).equals(s.toLowerCase());
        }
		log.debug("<<< Exiting main(args={})", args);
    }

    /**
     * Converts all of the characters in this {@code String} to lower case
     *
     * @param s the string to convert
     * @return the {@code String}, converted to lowercase.
     */
    public static String toLowerCase(String s) {
		log.debug(">>> Entering toLowerCase(s={})", s);
        char[] values = s.toCharArray();
        for (int i = 0; i < values.length; ++i) {
            if (Character.isLetter(values[i]) && Character.isUpperCase(values[i])) {
                values[i] = Character.toLowerCase(values[i]);
            }
        }
		log.debug("<<< Exiting toLowerCase(s={})", s);
        return new String(values);
    }
}
