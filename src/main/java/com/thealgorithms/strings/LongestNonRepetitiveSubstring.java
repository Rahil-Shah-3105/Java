package com.thealgorithms.strings;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class for finding the length of the longest substring without repeating characters.
 */
final class LongestNonRepetitiveSubstring {
	private static final Logger log = LoggerFactory.getLogger(LongestNonRepetitiveSubstring.class);
    private LongestNonRepetitiveSubstring() {
	log.debug(">>> Entering LongestNonRepetitiveSubstring()");
    }

    /**
     * Finds the length of the longest substring without repeating characters.
     *
     * Uses the sliding window technique with a HashMap to track
     * the last seen index of each character.
     *
     * Time Complexity: O(n), where n is the length of the input string.
     * Space Complexity: O(min(n, m)), where m is the size of the character set.
     *
     * @param s the input string
     * @return the length of the longest non-repetitive substring
     */
    public static int lengthOfLongestSubstring(String s) {
		log.debug(">>> Entering lengthOfLongestSubstring(s={})", s);
        int maxLength = 0;
        int start = 0;
		log.debug("lengthOfLongestSubstring(s={}): maxLength → {}", s, maxLength);
        Map<Character, Integer> charIndexMap = new HashMap<>();
		log.debug("lengthOfLongestSubstring(s={}): charIndexMap → {}", s, charIndexMap);

        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);
			log.debug("lengthOfLongestSubstring(s={}): currentChar → {}", s, currentChar);

            // If the character is already in the map and its index is within the current window
            if (charIndexMap.containsKey(currentChar) && charIndexMap.get(currentChar) >= start) {
                // Move the start to the position right after the last occurrence of the current character
                start = charIndexMap.get(currentChar) + 1;
            }

            // Update the last seen index of the current character
            charIndexMap.put(currentChar, i);

            // Calculate the maximum length of the substring without repeating characters
            maxLength = Math.max(maxLength, i - start + 1);
        }

		log.debug("<<< Exiting lengthOfLongestSubstring(s={})", s);
        return maxLength;
    }
}
