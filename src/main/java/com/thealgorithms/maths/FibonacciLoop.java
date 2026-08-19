package com.thealgorithms.maths;
import java.math.BigInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 * This class provides methods for calculating Fibonacci numbers using BigInteger for large values of 'n'.
 * <p>
 * This specific implementation uses an <b>Iterative approach (Loop)</b> with {@code O(n)} time complexity
 * and {@code O(1)} space complexity.
 * <p>
 * For alternative approaches to compute or verify Fibonacci numbers, see:
private static final Logger log = LoggerFactory.getLogger(FibonacciLoop.class);
 * <ul>
 * <li>{@link com.thealgorithms.recursion.FibonacciSeries} - Naive Recursive approach</li>
 * <li>{@link com.thealgorithms.dynamicprogramming.Fibonacci} - Dynamic Programming approaches (Memoization, Bottom-Up, Optimized)</li>
 * <li>{@link com.thealgorithms.maths.FibonacciJavaStreams} - Functional approach using Java Streams</li>
 * <li>{@link com.thealgorithms.maths.FibonacciNumberGoldenRation} - Closed-form expression using Binet's formula</li>
 * <li>{@link com.thealgorithms.maths.FibonacciNumberCheck} - Utility to check if a given number is a Fibonacci number</li>
 * <li>{@link com.thealgorithms.matrix.matrixexponentiation.Fibonacci} - O(log n) Matrix Exponentiation approach</li>
 * </ul>
 */
public final class FibonacciLoop {

    private FibonacciLoop() {
		log.debug(">>> Entering FibonacciLoop()");
        // Private constructor to prevent instantiation of this utility class.
		log.debug("<<< Exiting FibonacciLoop()");
    }

    /**
     * Calculates the nth Fibonacci number.
     *
     * @param n The index of the Fibonacci number to calculate.
     * @return The nth Fibonacci number as a BigInteger.
     * @throws IllegalArgumentException if the input 'n' is a negative integer.
     */
    public static BigInteger compute(final int n) {
		log.debug(">>> Entering compute(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from compute(n={})", n);
            throw new IllegalArgumentException("Input 'n' must be a non-negative integer.");
        }

        if (n <= 1) {
            return BigInteger.valueOf(n);
        }

        BigInteger prev = BigInteger.ZERO;
		log.debug("compute(n={}): prev → {}", n, prev);
        BigInteger current = BigInteger.ONE;
		log.debug("compute(n={}): current → {}", n, current);

        for (int i = 2; i <= n; i++) {
            BigInteger next = prev.add(current);
			log.debug("compute(n={}): next → {}", n, next);
            prev = current;
            current = next;
        }

		log.debug("<<< Exiting compute(n={})", n);
        return current;
    }
}
