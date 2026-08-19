package com.thealgorithms.slidingwindow;

import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Finds the minimum window substring in 's' that contains all characters of 't'.
 *
 * Worst-case performance O(n)
 * Best-case performance O(n)
 * Average performance O(n)
 * Worst-case space complexity O(1)
 *
 * @author https://github.com/Chiefpatwal
 */
public final class MinimumWindowSubstring {
	private static final Logger log = LoggerFactory.getLogger(MinimumWindowSubstring.class);
    // Prevent instantiation
    private MinimumWindowSubstring() {
	log.debug(">>> Entering MinimumWindowSubstring()");
    }

    /**
     * Finds the minimum window substring of 's' containing all characters of 't'.
     *
     * @param s The input string to search within.
     * @param t The string with required characters.
     * @return The minimum window substring, or empty string if not found.
     */
    public static String minWindow(String s, String t) {
		log.debug(">>> Entering minWindow(s={},t={})", s, t);
        if (s.length() < t.length()) {
            return "";
        }

        HashMap<Character, Integer> tFreq = new HashMap<>();
		log.debug("minWindow(s={},t={}): tFreq → {}", s, t, tFreq);
        for (char c : t.toCharArray()) {
            tFreq.put(c, tFreq.getOrDefault(c, 0) + 1);
        }

        HashMap<Character, Integer> windowFreq = new HashMap<>();
		log.debug("minWindow(s={},t={}): windowFreq → {}", s, t, windowFreq);
        int left = 0;
        int right = 0;
        int minLen = Integer.MAX_VALUE;
		log.debug("minWindow(s={},t={}): minLen → {}", s, t, minLen);
        int count = 0;
		log.debug("minWindow(s={},t={}): count → {}", s, t, count);
        String result = "";
		log.debug("minWindow(s={},t={}): result → {}", s, t, result);

        while (right < s.length()) {
            char c = s.charAt(right);
			log.debug("minWindow(s={},t={}): c → {}", s, t, c);
            windowFreq.put(c, windowFreq.getOrDefault(c, 0) + 1);

            if (tFreq.containsKey(c) && windowFreq.get(c).intValue() <= tFreq.get(c).intValue()) {
                count++;
            }

            while (count == t.length()) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    result = s.substring(left, right + 1);
                }

                char leftChar = s.charAt(left);
				log.debug("minWindow(s={},t={}): leftChar → {}", s, t, leftChar);
                windowFreq.put(leftChar, windowFreq.get(leftChar) - 1);
                if (tFreq.containsKey(leftChar) && windowFreq.get(leftChar) < tFreq.get(leftChar)) {
                    count--;
                }
                left++;
            }
            right++;
        }
		log.debug("<<< Exiting minWindow(s={},t={})", s, t);
        return result;
    }
}
