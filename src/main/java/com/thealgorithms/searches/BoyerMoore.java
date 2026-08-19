package com.thealgorithms.searches;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Boyer-Moore string search algorithm.
 * Efficient algorithm for substring search.
 * https://en.wikipedia.org/wiki/Boyer%E2%80%93Moore_string-search_algorithm
 */
public class BoyerMoore {
private static final Logger log = LoggerFactory.getLogger(BoyerMoore.class);

    private final int radix; // Radix (number of possible characters)
    private final int[] right; // Bad character rule table
    private final String pattern;

    public BoyerMoore(String pat) {
		log.debug(">>> Entering BoyerMoore(pat={})", pat);
        this.pattern = pat;
        this.radix = 256;
		log.debug("BoyerMoore(pat={}): this.pattern → {}", pat, this.pattern);
        this.right = new int[radix];

		log.debug("BoyerMoore(pat={}): this.radix → {}", pat, this.radix);
        for (int c = 0; c < radix; c++) {
            right[c] = -1;
			log.debug("BoyerMoore(pat={}): this.right → {}", pat, this.right);
        }

        for (int j = 0; j < pat.length(); j++) {
            right[pat.charAt(j)] = j;
        }
		log.debug("<<< Exiting BoyerMoore(pat={})", pat);
    }

    public int search(String text) {
		log.debug(">>> Entering search(text={})", text);
        if (pattern.isEmpty()) {
            return 0;
        }

        int m = pattern.length();
		log.debug("search(text={}): m → {}", text, m);
        int n = text.length();
		log.debug("search(text={}): n → {}", text, n);

        int skip;
        for (int i = 0; i <= n - m; i += skip) {
            skip = 0;
            for (int j = m - 1; j >= 0; j--) {
				log.debug("search(text={}): skip → {}", text, skip);
                char txtChar = text.charAt(i + j);
				log.debug("search(text={}): txtChar → {}", text, txtChar);
                char patChar = pattern.charAt(j);
				log.debug("search(text={}): patChar → {}", text, patChar);
                if (patChar != txtChar) {
                    skip = Math.max(1, j - right[txtChar]);
                    break;
                }
            }
            if (skip == 0) {
                return i; // Match found
            }
        }

		log.debug("<<< Exiting search(text={})", text);
        return -1; // No match
    }

    public static int staticSearch(String text, String pattern) {
		log.debug(">>> Entering staticSearch(text={},pattern={})", text, pattern);
		log.debug("<<< Exiting staticSearch(text={},pattern={})", text, pattern);
        return new BoyerMoore(pattern).search(text);
    }
}
