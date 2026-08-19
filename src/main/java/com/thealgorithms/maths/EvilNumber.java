package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * In number theory, an evil number is a non-negative integer that has an even number of 1s in its binary expansion.
 * Non-negative integers that are not evil are called odious numbers.
 *
 * Evil Number Wiki: https://en.wikipedia.org/wiki/Evil_number
 * Odious Number Wiki: https://en.wikipedia.org/wiki/Odious_number
 */
public final class EvilNumber {
private static final Logger log = LoggerFactory.getLogger(EvilNumber.class);

    private EvilNumber() {
	log.debug(">>> Entering EvilNumber()");
    }

    // Function to count number of one bits in a number using bitwise operators
    private static int countOneBits(int number) {
		log.debug(">>> Entering countOneBits(number={})", number);
        int oneBitCounter = 0;
        while (number > 0) {
            oneBitCounter += number & 1; // increment count if last bit is 1
            number >>= 1; // right shift to next bit
        }
		log.debug("<<< Exiting countOneBits(number={})", number);
        return oneBitCounter;
    }

    /**
     * Check either {@code number} is an Evil number or Odious number
     *
     * @param number the number
     * @return {@code true} if {@code number} is an Evil number, otherwise false (in case of of Odious number)
     */
    public static boolean isEvilNumber(int number) {
		log.debug(">>> Entering isEvilNumber(number={})", number);
        if (number < 0) {
			log.warn("Throwing IllegalArgumentException from isEvilNumber(number={})", number);
            throw new IllegalArgumentException("Negative numbers are not allowed.");
        }

        int noOfOneBits = countOneBits(number);
		log.debug("isEvilNumber(number={}): noOfOneBits → {}", number, noOfOneBits);
		log.debug("<<< Exiting isEvilNumber(number={})", number);
        return noOfOneBits % 2 == 0;
    }
}
