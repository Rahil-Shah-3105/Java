package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A utility class for computing exponentiation (power) of integers.
 * <p>
 * This class provides a method to calculate the value of a base raised to a given exponent using a simple iterative approach.
 * For example, given a base {@code a} and an exponent {@code b}, the class computes {@code a}<sup>{@code b}</sup>.
 * </p>
 */
public final class Pow {
	private static final Logger log = LoggerFactory.getLogger(Pow.class);
    private Pow() {
	log.debug(">>> Entering Pow()");
    }

    /**
     * Computes the value of the base raised to the power of the exponent.
     * <p>
     * The method calculates {@code a}<sup>{@code b}</sup> by iteratively multiplying the base {@code a} with itself {@code b} times.
     * If the exponent {@code b} is negative, an {@code IllegalArgumentException} is thrown.
     * </p>
     *
     * @param a the base of the exponentiation. Must be a non-negative integer.
     * @param b the exponent to which the base {@code a} is raised. Must be a non-negative integer.
     * @return the result of {@code a}<sup>{@code b}</sup> as a {@code long}.
     * @throws IllegalArgumentException if {@code b} is negative.
     */
    public static long pow(int a, int b) {
		log.debug(">>> Entering pow(a={},b={})", a, b);
        if (b < 0) {
			log.warn("Throwing IllegalArgumentException from pow(a={},b={})", a, b);
            throw new IllegalArgumentException("Exponent must be non-negative.");
        }
        long result = 1;
		log.debug("pow(a={},b={}): result → {}", a, b, result);
        for (int i = 1; i <= b; i++) {
            result *= a;
        }
		log.debug("<<< Exiting pow(a={},b={})", a, b);
        return result;
    }
}
