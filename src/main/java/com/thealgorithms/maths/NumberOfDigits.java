package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Find the number of digits in a number.
 */
public final class NumberOfDigits {
	private static final Logger log = LoggerFactory.getLogger(NumberOfDigits.class);
    private NumberOfDigits() {
	log.debug(">>> Entering NumberOfDigits()");
    }
    /**
     * Find the number of digits in a number.
     *
     * @param number number to find
     * @return number of digits of given number
     */
    public static int numberOfDigits(int number) {
		log.debug(">>> Entering numberOfDigits(number={})", number);
        int digits = 0;
        do {
            digits++;
            number /= 10;
        } while (number != 0);
		log.debug("<<< Exiting numberOfDigits(number={})", number);
        return digits;
    }

    /**
     * Find the number of digits in a number fast version.
     *
     * @param number number to find
     * @return number of digits of given number
     */
    public static int numberOfDigitsFast(int number) {
		log.debug(">>> Entering numberOfDigitsFast(number={})", number);
		log.debug("<<< Exiting numberOfDigitsFast(number={})", number);
        return number == 0 ? 1 : (int) Math.floor(Math.log10(Math.abs(number)) + 1);
    }

    /**
     * Find the number of digits in a number faster version.
     *
     * @param number number to find
     * @return number of digits of given number
     */
    public static int numberOfDigitsFaster(int number) {
		log.debug(">>> Entering numberOfDigitsFaster(number={})", number);
		log.debug("<<< Exiting numberOfDigitsFaster(number={})", number);
        return number < 0 ? (-number + "").length() : (number + "").length();
    }

    /**
     * Find the number of digits in a number using recursion.
     *
     * @param number number to find
     * @return number of digits of given number
     */
    public static int numberOfDigitsRecursion(int number) {
		log.debug(">>> Entering numberOfDigitsRecursion(number={})", number);
		log.debug("<<< Exiting numberOfDigitsRecursion(number={})", number);
        return number / 10 == 0 ? 1 : 1 + numberOfDigitsRecursion(number / 10);
    }
}
