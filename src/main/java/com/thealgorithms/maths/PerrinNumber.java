package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
// author: Vraj Prajapati @Rosander0

/**
 * The Perrin Sequence is a sequence of integers defined by the recurrence relation:
private static final Logger log = LoggerFactory.getLogger(PerrinNumber.class);
 * P(n) = P(n-2) + P(n-3) with initial values P(0) = 3, P(1) = 0, P(2) = 2.
 * Example: 3, 0, 2, 3, 2, 5, 5, 7, 10, 12, 17, 22, 29, 39, 51...
 *
 * Note: The Perrin Sequence uses the same recurrence relation as the Padovan Sequence
 * but has different initial values.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Perrin_number">
 *     Wikipedia: Perrin Number</a>
 * @see PadovanSequence
 */
public final class PerrinNumber {

    private PerrinNumber() {
		log.debug(">>> Entering PerrinNumber()");
        // Utility class
		log.debug("<<< Exiting PerrinNumber()");
    }

    /**
     * Calculates the nth term of the Perrin Sequence.
     *
     * @param n the index of the sequence (must be non-negative)
     * @return the nth term of the Perrin Sequence
     */
    public static long perrin(final int n) {
		log.debug(">>> Entering perrin(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from perrin(n={})", n);
            throw new IllegalArgumentException("Input must be non-negative!");
        }
        if (n == 0) {
            return 3;
        }
        if (n == 1) {
            return 0;
        }
        if (n == 2) {
            return 2;
        }
        long a = 3;
		log.debug("perrin(n={}): a → {}", n, a);
        long b = 0;
		log.debug("perrin(n={}): b → {}", n, b);
        long c = 2;
		log.debug("perrin(n={}): c → {}", n, c);
        long result = 0;
		log.debug("perrin(n={}): result → {}", n, result);
        for (int i = 3; i <= n; i++) {
            result = a + b;
            a = b;
            b = c;
            c = result;
        }
		log.debug("<<< Exiting perrin(n={})", n);
        return result;
    }
}
