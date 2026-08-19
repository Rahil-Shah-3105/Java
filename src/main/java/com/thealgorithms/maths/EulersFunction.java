package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for computing
 * <a href="https://en.wikipedia.org/wiki/Euler%27s_totient_function">Euler's totient function</a>.
 */
public final class EulersFunction {
	private static final Logger log = LoggerFactory.getLogger(EulersFunction.class);
    private EulersFunction() {
	log.debug(">>> Entering EulersFunction()");
    }

    /**
     * Validates that the input is a positive integer.
     *
     * @param n the input number to validate
     * @throws IllegalArgumentException if {@code n} is non-positive
     */
    private static void checkInput(int n) {
		log.debug(">>> Entering checkInput(n={})", n);
        if (n <= 0) {
			log.warn("Throwing IllegalArgumentException from checkInput(n={})", n);
		log.debug("<<< Exiting checkInput(n={})", n);
            throw new IllegalArgumentException("n must be positive.");
        }
    }

    /**
     * Computes the value of Euler's totient function for a given input.
     * This function has a time complexity of O(sqrt(n)).
     *
     * @param n the input number
     * @return the value of Euler's totient function for the given input
     * @throws IllegalArgumentException if {@code n} is non-positive
     */
    public static int getEuler(int n) {
		log.debug(">>> Entering getEuler(n={})", n);
        checkInput(n);
        int result = n;
		log.debug("getEuler(n={}): result → {}", n, result);
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                while (n % i == 0) {
                    n /= i;
                }
                result -= result / i;
            }
        }
        if (n > 1) {
            result -= result / n;
        }
		log.debug("<<< Exiting getEuler(n={})", n);
        return result;
    }
}
