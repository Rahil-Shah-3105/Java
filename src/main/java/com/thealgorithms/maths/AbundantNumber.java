package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * In number theory, an abundant number or excessive number is a positive integer for which
 * the sum of its proper divisors is greater than the number.
 * Equivalently, it is a number for which the sum of proper divisors (or aliquot sum) is greater than n.
 *
 * The integer 12 is the first abundant number. Its proper divisors are 1, 2, 3, 4 and 6 for a total of 16.
 *
 * Wiki: https://en.wikipedia.org/wiki/Abundant_number
 */
public final class AbundantNumber {
private static final Logger log = LoggerFactory.getLogger(AbundantNumber.class);

    private AbundantNumber() {
	log.debug(">>> Entering AbundantNumber()");
    }

    // Function to calculate sum of all divisors including n
    private static int sumOfDivisors(int n) {
		log.debug(">>> Entering sumOfDivisors(n={})", n);
        int sum = 1 + n; // 1 and n are always divisors
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                sum += i; // adding divisor to sum
            }
        }
		log.debug("<<< Exiting sumOfDivisors(n={})", n);
        return sum;
    }

    // Common validation method
    private static void validatePositiveNumber(int number) {
		log.debug(">>> Entering validatePositiveNumber(number={})", number);
        if (number <= 0) {
			log.warn("Throwing IllegalArgumentException from validatePositiveNumber(number={})", number);
		log.debug("<<< Exiting validatePositiveNumber(number={})", number);
            throw new IllegalArgumentException("Number must be positive.");
        }
    }

    /**
     * Check if {@code number} is an Abundant number or not by checking sum of divisors > 2n
     *
     * @param number the number
     * @return {@code true} if {@code number} is an Abundant number, otherwise false
     */
    public static boolean isAbundant(int number) {
		log.debug(">>> Entering isAbundant(number={})", number);
        validatePositiveNumber(number);

		log.debug("<<< Exiting isAbundant(number={})", number);
        return sumOfDivisors(number) > 2 * number;
    }

    /**
     * Check if {@code number} is an Abundant number or not by checking Aliquot Sum > n
     *
     * @param number the number
     * @return {@code true} if {@code number} is a Abundant number, otherwise false
     */
    public static boolean isAbundantNumber(int number) {
		log.debug(">>> Entering isAbundantNumber(number={})", number);
        validatePositiveNumber(number);

		log.debug("<<< Exiting isAbundantNumber(number={})", number);
        return AliquotSum.getAliquotSum(number) > number;
    }
}
