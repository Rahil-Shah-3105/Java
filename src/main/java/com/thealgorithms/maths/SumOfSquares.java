package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of Lagrange's Four Square Theorem
 * Find minimum number of perfect squares that sum to given number
 *
 * @see <a href="https://en.wikipedia.org/wiki/Lagrange%27s_four-square_theorem">Lagrange's Four Square Theorem</a>
 */
public final class SumOfSquares {
private static final Logger log = LoggerFactory.getLogger(SumOfSquares.class);

    private SumOfSquares() {
		log.debug(">>> Entering SumOfSquares()");
        // Utility class
		log.debug("<<< Exiting SumOfSquares()");
    }

    /**
     * Find minimum number of perfect squares that sum to n
     *
     * @param n the target number (must be non-negative)
     * @return minimum number of squares needed
     * @throws IllegalArgumentException if n is negative
     */
    public static int minSquares(int n) {
		log.debug(">>> Entering minSquares(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from minSquares(n={})", n);
            throw new IllegalArgumentException("Input must be non-negative");
        }

        if (isPerfectSquare(n)) {
            return 1;
        }

        for (int i = 1; i * i <= n; i++) {
            int remaining = n - i * i;
            if (isPerfectSquare(remaining)) {
                return 2;
            }
        }

        // Legendre's three-square theorem
        int temp = n;
        while (temp % 4 == 0) {
            temp /= 4;
        }
        if (temp % 8 == 7) {
		log.debug("<<< Exiting minSquares(n={})", n);
            return 4;
        }

        return 3;
    }

    private static boolean isPerfectSquare(int n) {
		log.debug(">>> Entering isPerfectSquare(n={})", n);
        if (n < 0) {
            return false;
        }
        int root = (int) Math.sqrt(n);
		log.warn("isPerfectSquare(n={}): root → {}", n, root);
		log.debug("<<< Exiting isPerfectSquare(n={})", n);
        return root * root == n;
    }
}
