package com.thealgorithms.strings;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of Knuth–Morris–Pratt algorithm Usage: see the main function
 * for an example
 */
public final class KMP {
	private static final Logger log = LoggerFactory.getLogger(KMP.class);
    private KMP() {
	log.debug(">>> Entering KMP()");
    }

    /**
     * find the starting index in string haystack[] that matches the search word P[]
     *
     * @param haystack The text to be searched
     * @param needle   The pattern to be searched for
     * @return A list of starting indices where the pattern is found
     */
    public static List<Integer> kmpMatcher(final String haystack, final String needle) {
		log.debug(">>> Entering kmpMatcher(haystack={},needle={})", haystack, needle);
        List<Integer> occurrences = new ArrayList<>();
        if (haystack == null || needle == null || needle.isEmpty()) {
			log.debug("kmpMatcher(haystack={},needle={}): occurrences → {}", haystack, needle, occurrences);
            return occurrences;
        }

        final int m = haystack.length();
		log.debug("kmpMatcher(haystack={},needle={}): m → {}", haystack, needle, m);
        final int n = needle.length();
		log.debug("kmpMatcher(haystack={},needle={}): n → {}", haystack, needle, n);
        final int[] pi = computePrefixFunction(needle);
        int q = 0;
		log.debug("kmpMatcher(haystack={},needle={}): q → {}", haystack, needle, q);
        for (int i = 0; i < m; i++) {
            while (q > 0 && haystack.charAt(i) != needle.charAt(q)) {
                q = pi[q - 1];
            }

            if (haystack.charAt(i) == needle.charAt(q)) {
                q++;
            }

            if (q == n) {
                occurrences.add(i + 1 - n);
                q = pi[q - 1];
            }
        }
		log.debug("<<< Exiting kmpMatcher(haystack={},needle={})", haystack, needle);
        return occurrences;
    }

    // return the prefix function
    private static int[] computePrefixFunction(final String p) {
		log.debug(">>> Entering computePrefixFunction(p={})", p);
        final int n = p.length();
        final int[] pi = new int[n];
		log.debug("computePrefixFunction(p={}): n → {}", p, n);
        pi[0] = 0;
        int q = 0;
		log.debug("computePrefixFunction(p={}): q → {}", p, q);
        for (int i = 1; i < n; i++) {
            while (q > 0 && p.charAt(q) != p.charAt(i)) {
                q = pi[q - 1];
            }

            if (p.charAt(q) == p.charAt(i)) {
                q++;
            }

            pi[i] = q;
        }
		log.debug("<<< Exiting computePrefixFunction(p={})", p);
        return pi;
    }
}
