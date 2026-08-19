package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CharactersSame {
	private static final Logger log = LoggerFactory.getLogger(CharactersSame.class);
    private CharactersSame() {
	log.debug(">>> Entering CharactersSame()");
    }

    /**
     * Checks if all characters in the string are the same.
     *
     * @param s the string to check
     * @return {@code true} if all characters in the string are the same or if the string is empty, otherwise {@code false}
     */
    public static boolean isAllCharactersSame(String s) {
		log.debug(">>> Entering isAllCharactersSame(s={})", s);
        if (s.isEmpty()) {
            return true; // Empty strings can be considered as having "all the same characters"
        }

        char firstChar = s.charAt(0);
		log.debug("isAllCharactersSame(s={}): firstChar → {}", s, firstChar);
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != firstChar) {
                return false;
            }
        }
		log.debug("<<< Exiting isAllCharactersSame(s={})", s);
        return true;
    }
}
