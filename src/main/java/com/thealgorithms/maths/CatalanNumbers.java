package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Calculate Catalan Numbers
 */
public final class CatalanNumbers {
	private static final Logger log = LoggerFactory.getLogger(CatalanNumbers.class);
    private CatalanNumbers() {
	log.debug(">>> Entering CatalanNumbers()");
    }

    /**
     * Calculate the nth Catalan number using a recursive formula.
     *
     * @param n the index of the Catalan number to compute
     * @return the nth Catalan number
     */
    public static long catalan(final int n) {
		log.debug(">>> Entering catalan(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from catalan(n={})", n);
		log.debug("<<< Exiting catalan(n={})", n);
            throw new IllegalArgumentException("Index must be non-negative");
        }
        return factorial(2 * n) / (factorial(n + 1) * factorial(n));
    }

    /**
     * Calculate the factorial of a number.
     *
     * @param n the number to compute the factorial for
     * @return the factorial of n
     */
    private static long factorial(final int n) {
		log.debug(">>> Entering factorial(n={})", n);
        if (n == 0 || n == 1) {
            return 1;
        }
        long result = 1;
		log.debug("factorial(n={}): result → {}", n, result);
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
		log.debug("<<< Exiting factorial(n={})", n);
        return result;
    }
}
