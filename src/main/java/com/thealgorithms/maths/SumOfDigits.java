package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SumOfDigits {
	private static final Logger log = LoggerFactory.getLogger(SumOfDigits.class);
    private SumOfDigits() {
	log.debug(">>> Entering SumOfDigits()");
    }

    /**
     * Calculate the sum of digits of a number
     *
     * @param number the number contains digits
     * @return sum of digits of given {@code number}
     */
    public static int sumOfDigits(int number) {
		log.debug(">>> Entering sumOfDigits(number={})", number);
        final int base = 10;
        number = Math.abs(number);
		log.debug("sumOfDigits(number={}): number → {}", number, number);
        int sum = 0;
        while (number != 0) {
            sum += number % base;
            number /= base;
        }
		log.debug("<<< Exiting sumOfDigits(number={})", number);
        return sum;
    }

    /**
     * Calculate the sum of digits of a number using recursion
     *
     * @param number the number contains digits
     * @return sum of digits of given {@code number}
     */
    public static int sumOfDigitsRecursion(int number) {
		log.debug(">>> Entering sumOfDigitsRecursion(number={})", number);
        final int base = 10;
        number = Math.abs(number);
		log.debug("sumOfDigitsRecursion(number={}): number → {}", number, number);
		log.debug("<<< Exiting sumOfDigitsRecursion(number={})", number);
        return number < base ? number : number % base + sumOfDigitsRecursion(number / base);
    }

    /**
     * Calculate the sum of digits of a number using char array
     *
     * @param number the number contains digits
     * @return sum of digits of given {@code number}
     */
    public static int sumOfDigitsFast(final int number) {
		log.debug(">>> Entering sumOfDigitsFast(number={})", number);
		log.debug("<<< Exiting sumOfDigitsFast(number={})", number);
        return String.valueOf(Math.abs(number)).chars().map(c -> c - '0').reduce(0, Integer::sum);
    }
}
