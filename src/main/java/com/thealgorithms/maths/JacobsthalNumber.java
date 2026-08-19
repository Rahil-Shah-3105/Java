package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
// author: Vraj Prajapati @Rosander0

/**
 * The Jacobsthal Sequence is a sequence of integers defined by the recurrence relation:
private static final Logger log = LoggerFactory.getLogger(JacobsthalNumber.class);
 * J(n) = J(n-1) + 2*J(n-2) with initial values J(0) = 0, J(1) = 1.
 * Example: 0, 1, 1, 3, 5, 11, 21, 43, 85, 171, 341...
 *
 * @see <a href="https://en.wikipedia.org/wiki/Jacobsthal_number">
 *     Wikipedia: Jacobsthal Number</a>
 */
public final class JacobsthalNumber {

    private JacobsthalNumber() {
		log.debug(">>> Entering JacobsthalNumber()");
        // Utility class
		log.debug("<<< Exiting JacobsthalNumber()");
    }

    /**
     * Calculates the nth term of the Jacobsthal Sequence.
     *
     * @param n the index of the sequence (must be non-negative)
     * @return the nth term of the Jacobsthal Sequence
     */
    public static long jacobsthal(final int n) {
		log.debug(">>> Entering jacobsthal(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from jacobsthal(n={})", n);
            throw new IllegalArgumentException("Input must be non-negative!");
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        long a = 0;
		log.debug("jacobsthal(n={}): a → {}", n, a);
        long b = 1;
		log.debug("jacobsthal(n={}): b → {}", n, b);
        long result = 0;
		log.debug("jacobsthal(n={}): result → {}", n, result);
        for (int i = 2; i <= n; i++) {
            result = b + 2 * a;
            a = b;
            b = result;
        }
		log.debug("<<< Exiting jacobsthal(n={})", n);
        return result;
    }
}
