package com.thealgorithms.slidingwindow;
import java.util.HashSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The Longest Substring Without Repeating Characters algorithm finds the length of
 * the longest substring without repeating characters in a given string.
 *
 * <p>
 * Worst-case performance O(n)
 * Best-case performance O(n)
 * Average performance O(n)
 * Worst-case space complexity O(min(n, m)), where n is the length of the string
 * and m is the size of the character set.
 *
 * @author  (https://github.com/Chiefpatwal)
 */
public final class LongestSubstringWithoutRepeatingCharacters {
private static final Logger log = LoggerFactory.getLogger(LongestSubstringWithoutRepeatingCharacters.class);

    // Prevent instantiation
    private LongestSubstringWithoutRepeatingCharacters() {
	log.debug(">>> Entering LongestSubstringWithoutRepeatingCharacters()");
    }

    /**
     * This method finds the length of the longest substring without repeating characters.
     *
     * @param s is the input string
     * @return the length of the longest substring without repeating characters
     */
    public static int lengthOfLongestSubstring(String s) {
		log.debug(">>> Entering lengthOfLongestSubstring(s={})", s);
        int maxLength = 0;
        int left = 0;
		log.debug("lengthOfLongestSubstring(s={}): maxLength → {}", s, maxLength);
        HashSet<Character> charSet = new HashSet<>();
		log.debug("lengthOfLongestSubstring(s={}): charSet → {}", s, charSet);

        for (int right = 0; right < s.length(); right++) {
			log.debug("lengthOfLongestSubstring(s={}): right → {}", s, right);
            // If the character is already in the set, remove characters from the left
            while (charSet.contains(s.charAt(right))) {
                charSet.remove(s.charAt(left));
                left++;
            }
            charSet.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }

		log.debug("<<< Exiting lengthOfLongestSubstring(s={})", s);
        return maxLength;
    }
}
