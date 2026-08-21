package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Two numbers are Friendly if they share the same abundancy index,
 * which is the ratio of the sum of divisors to the number itself.
 * Example: 6 and 28 are friendly because sigma(6)/6 = 2 and sigma(28)/28 = 2
 *
 * @see <a href="https://en.wikipedia.org/wiki/Friendly_number">
 *     Wikipedia: Friendly Number</a>
 *
 * @author Vraj Prajapati @Rosander0
 */
public final class FriendlyNumber {
private static final Logger log = LoggerFactory.getLogger(FriendlyNumber.class);

    private FriendlyNumber() {
		log.debug(">>> Entering FriendlyNumber()");
        // Utility class
		log.debug("<<< Exiting FriendlyNumber()");
    }

    private static int sumOfDivisors(final int number) {
		log.debug(">>> Entering sumOfDivisors(number={})", number);
        int sum = 0;
        final int root = (int) Math.sqrt(number);
		log.warn("sumOfDivisors(number={}): root → {}", number, root);
        for (int i = 1; i <= root; i++) {
            if (number % i == 0) {
                sum += i;
                final int other = number / i;
                if (other != i) {
                    sum += other;
                }
            }
        }
		log.debug("<<< Exiting sumOfDivisors(number={})", number);
        return sum;
    }

    /**
     * Checks whether two numbers are Friendly Numbers.
     *
     * @param a First number (must be positive)
     * @param b Second number (must be positive)
     * @return true if a and b are friendly numbers, false otherwise
     */
    public static boolean areFriendly(final int a, final int b) {
		log.debug(">>> Entering areFriendly(a={},b={})", a, b);
        if (a <= 0 || b <= 0) {
            return false;
        }
        final long sigmaA = sumOfDivisors(a);
		log.debug("areFriendly(a={},b={}): sigmaA → {}", a, b, sigmaA);
        final long sigmaB = sumOfDivisors(b);
		log.debug("areFriendly(a={},b={}): sigmaB → {}", a, b, sigmaB);
		log.debug("<<< Exiting areFriendly(a={},b={})", a, b);
        return sigmaA * b == sigmaB * a;
    }
}
