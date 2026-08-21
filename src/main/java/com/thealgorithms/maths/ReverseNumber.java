package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @brief utility class reversing numbers
 */
public final class ReverseNumber {
	private static final Logger log = LoggerFactory.getLogger(ReverseNumber.class);
    private ReverseNumber() {
	log.debug(">>> Entering ReverseNumber()");
    }

    /**
     * @brief reverses the input number
     * @param number the input number
     * @exception IllegalArgumentException number is negative
     * @return the number created by reversing the order of digits of the input number
     */
    public static int reverseNumber(int number) {
		log.debug(">>> Entering reverseNumber(number={})", number);
        if (number < 0) {
			log.warn("Throwing IllegalArgumentException from reverseNumber(number={})", number);
            throw new IllegalArgumentException("number must be nonnegative.");
        }

        int result = 0;
		log.debug("reverseNumber(number={}): result → {}", number, result);
        while (number > 0) {
            result *= 10;
            result += number % 10;
            number /= 10;
        }
		log.debug("<<< Exiting reverseNumber(number={})", number);
        return result;
    }
}
