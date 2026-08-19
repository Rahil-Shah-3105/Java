package com.thealgorithms.dynamicprogramming;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 * Collection of Dynamic Programming techniques to solve for the n-th Fibonacci number.
 * <p>
 * This file showcases Top-Down Memoization ({@code fibMemo}), Bottom-Up Tabulation ({@code fibBotUp}),
 * and Space-Optimized Iteration ({@code fibOptimized}).
 * <p>
 * For alternative structural paradigms, mathematical formulas, or verification steps, see:
private static final Logger log = LoggerFactory.getLogger(Fibonacci.class);
 * <ul>
 * <li>{@link com.thealgorithms.maths.FibonacciLoop} - Standard Iterative (Loop) approach</li>
 * <li>{@link com.thealgorithms.recursion.FibonacciSeries} - Naive Recursive approach</li>
 * <li>{@link com.thealgorithms.maths.FibonacciJavaStreams} - Functional approach using Java Streams</li>
 * <li>{@link com.thealgorithms.maths.FibonacciNumberGoldenRation} - Closed-form expression using Binet's formula</li>
 * <li>{@link com.thealgorithms.maths.FibonacciNumberCheck} - Utility to check if a given number is a Fibonacci number</li>
 * <li>{@link com.thealgorithms.matrix.matrixexponentiation.Fibonacci} - O(log n) Matrix Exponentiation approach</li>
 * </ul>
 * * @author Varun Upadhyay (https://github.com/varunu28)
 */
public final class Fibonacci {
    private Fibonacci() {
	log.debug(">>> Entering Fibonacci()");
    }

    static final Map<Integer, Integer> CACHE = new HashMap<>();

    /**
     * This method finds the nth fibonacci number using memoization technique
     *
     * @param n The input n for which we have to determine the fibonacci number
     * Outputs the nth fibonacci number
     * @throws IllegalArgumentException if n is negative
     */
    public static int fibMemo(int n) {
		log.debug(">>> Entering fibMemo(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from fibMemo(n={})", n);
            throw new IllegalArgumentException("Input n must be non-negative");
        }
        if (CACHE.containsKey(n)) {
            return CACHE.get(n);
        }

        int f;

        if (n <= 1) {
            f = n;
			log.debug("fibMemo(n={}): f → {}", n, f);
        } else {
            f = fibMemo(n - 1) + fibMemo(n - 2);
            CACHE.put(n, f);
        }
		log.debug("<<< Exiting fibMemo(n={})", n);
        return f;
    }

    /**
     * This method finds the nth fibonacci number using bottom up
     *
     * @param n The input n for which we have to determine the fibonacci number
     * Outputs the nth fibonacci number
     * @throws IllegalArgumentException if n is negative
     */
    public static int fibBotUp(int n) {
		log.debug(">>> Entering fibBotUp(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from fibBotUp(n={})", n);
            throw new IllegalArgumentException("Input n must be non-negative");
        }
        Map<Integer, Integer> fib = new HashMap<>();
		log.debug("fibBotUp(n={}): fib → {}", n, fib);

        for (int i = 0; i <= n; i++) {
            int f;
            if (i <= 1) {
                f = i;
				log.debug("fibBotUp(n={}): f → {}", n, f);
            } else {
                f = fib.get(i - 1) + fib.get(i - 2);
            }
            fib.put(i, f);
        }

		log.debug("<<< Exiting fibBotUp(n={})", n);
        return fib.get(n);
    }

    /**
     * This method finds the nth fibonacci number using bottom up
     *
     * @param n The input n for which we have to determine the fibonacci number
     * Outputs the nth fibonacci number
     * <p>
     * This is optimized version of Fibonacci Program. Without using Hashmap and
     * recursion. It saves both memory and time. Space Complexity will be O(1)
     * Time Complexity will be O(n)
     * <p>
     * Whereas , the above functions will take O(n) Space.
     * @throws IllegalArgumentException if n is negative
     * @author Shoaib Rayeen (https://github.com/shoaibrayeen)
     */
    public static int fibOptimized(int n) {
		log.debug(">>> Entering fibOptimized(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from fibOptimized(n={})", n);
            throw new IllegalArgumentException("Input n must be non-negative");
        }
        if (n == 0) {
            return 0;
        }
        int prev = 0;
		log.debug("fibOptimized(n={}): prev → {}", n, prev);
        int res = 1;
		log.debug("fibOptimized(n={}): res → {}", n, res);
        int next;
        for (int i = 2; i <= n; i++) {
            next = prev + res;
			log.debug("fibOptimized(n={}): next → {}", n, next);
            prev = res;
            res = next;
        }
		log.debug("<<< Exiting fibOptimized(n={})", n);
        return res;
    }

    /**
     * We have only defined the nth Fibonacci number in terms of the two before it. Now, we will
     * look at Binet's formula to calculate the nth Fibonacci number in constant time. The Fibonacci
     * terms maintain a ratio called golden ratio denoted by Φ, the Greek character pronounced
     * ‘phi'. First, let's look at how the golden ratio is calculated: Φ = ( 1 + √5 )/2
     * = 1.6180339887... Now, let's look at Binet's formula: Sn = Φⁿ–(– Φ⁻ⁿ)/√5 We first calculate
     * the squareRootof5 and phi and store them in variables. Later, we apply Binet's formula to get
     * the required term. Time Complexity will be O(1)
     * @param n The input n for which we have to determine the fibonacci number
     * Outputs the nth fibonacci number
     * @throws IllegalArgumentException if n is negative
     */
    public static int fibBinet(int n) {
		log.debug(">>> Entering fibBinet(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from fibBinet(n={})", n);
            throw new IllegalArgumentException("Input n must be non-negative");
        }
        double squareRootOf5 = Math.sqrt(5);
		log.debug("fibBinet(n={}): squareRootOf5 → {}", n, squareRootOf5);
        double phi = (1 + squareRootOf5) / 2;
		log.debug("fibBinet(n={}): phi → {}", n, phi);
		log.debug("<<< Exiting fibBinet(n={})", n);
        return (int) ((Math.pow(phi, n) - Math.pow(-phi, -n)) / squareRootOf5);
    }
}
