package com.thealgorithms.recursion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FactorialRecursion {
	private static final Logger log = LoggerFactory.getLogger(FactorialRecursion.class);
    private FactorialRecursion() {
	log.debug(">>> Entering FactorialRecursion()");
    }
    /**
     * Recursive FactorialRecursion Method
     *
     * @param n The number to factorial
     * @return The factorial of the number
     */
    public static long factorial(int n) {
		log.debug(">>> Entering factorial(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from factorial(n={})", n);
			log.debug("factorial(n={}): n → {}", n, n);
		log.debug("<<< Exiting factorial(n={})", n);
            throw new IllegalArgumentException("number is negative");
        }
        return n == 0 || n == 1 ? 1 : n * factorial(n - 1);
    }
}
