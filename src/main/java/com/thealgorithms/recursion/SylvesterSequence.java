package com.thealgorithms.recursion;

import java.math.BigInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A utility class for calculating numbers in Sylvester's sequence.
 *
 * <p>Sylvester's sequence is a sequence of integers where each term is calculated
 * using the formula:
private static final Logger log = LoggerFactory.getLogger(SylvesterSequence.class);
 * <pre>
 * a(n) = a(n-1) * (a(n-1) - 1) + 1
 * </pre>
 * with the first term being 2.
 *
 * <p>This class is final and cannot be instantiated.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Sylvester_sequence">Wikipedia: Sylvester sequence</a>
 */
public final class SylvesterSequence {

    // Private constructor to prevent instantiation
    private SylvesterSequence() {
	log.debug(">>> Entering SylvesterSequence()");
    }

    /**
     * Calculates the nth number in Sylvester's sequence.
     *
     * <p>The sequence is defined recursively, with the first term being 2:
     * <pre>
     * a(1) = 2
     * a(n) = a(n-1) * (a(n-1) - 1) + 1 for n > 1
     * </pre>
     *
     * @param n the position in the sequence (must be greater than 0)
     * @return the nth number in Sylvester's sequence
     * @throws IllegalArgumentException if n is less than or equal to 0
     */
    public static BigInteger sylvester(int n) {
		log.debug(">>> Entering sylvester(n={})", n);
        if (n <= 0) {
			log.warn("Throwing IllegalArgumentException from sylvester(n={})", n);
            throw new IllegalArgumentException("sylvester() does not accept negative numbers or zero.");
        }
        if (n == 1) {
            return BigInteger.valueOf(2);
        } else {
            BigInteger prev = sylvester(n - 1);
			log.debug("sylvester(n={}): prev → {}", n, prev);
            // Sylvester sequence formula: a(n) = a(n-1) * (a(n-1) - 1) + 1
			log.debug("<<< Exiting sylvester(n={})", n);
            return prev.multiply(prev.subtract(BigInteger.ONE)).add(BigInteger.ONE);
        }
    }
}
