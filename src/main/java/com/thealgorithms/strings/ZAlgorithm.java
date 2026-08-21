/*
 * https://en.wikipedia.org/wiki/Z-algorithm
 */
package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ZAlgorithm {
private static final Logger log = LoggerFactory.getLogger(ZAlgorithm.class);

    private ZAlgorithm() {
		log.debug(">>> Entering ZAlgorithm()");
		log.debug("<<< Exiting ZAlgorithm()");
        throw new UnsupportedOperationException("Utility class");
    }

    public static int[] zFunction(String s) {
		log.debug(">>> Entering zFunction(s={})", s);
        int n = s.length();
        int[] z = new int[n];
		log.debug("zFunction(s={}): n → {}", s, n);
        int l = 0;
		log.debug("zFunction(s={}): l → {}", s, l);
        int r = 0;
		log.debug("zFunction(s={}): r → {}", s, r);

        for (int i = 1; i < n; i++) {
            if (i <= r) {
                z[i] = Math.min(r - i + 1, z[i - l]);
            }

            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
                z[i]++;
            }

            if (i + z[i] - 1 > r) {
                l = i;
                r = i + z[i] - 1;
            }
        }

		log.debug("<<< Exiting zFunction(s={})", s);
        return z;
    }

    public static int search(String text, String pattern) {
		log.debug(">>> Entering search(text={},pattern={})", text, pattern);
        String s = pattern + "$" + text;
        int[] z = zFunction(s);
		log.debug("search(text={},pattern={}): s → {}", text, pattern, s);
        int p = pattern.length();
		log.debug("search(text={},pattern={}): p → {}", text, pattern, p);

        for (int i = 0; i < z.length; i++) {
            if (z[i] == p) {
                return i - p - 1;
            }
        }
		log.debug("<<< Exiting search(text={},pattern={})", text, pattern);
        return -1;
    }
}
