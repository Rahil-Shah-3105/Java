package com.thealgorithms.conversions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class provides methods to convert a decimal number to a binary number.
 */
final class DecimalToBinary {
	private static final Logger log = LoggerFactory.getLogger(DecimalToBinary.class);
    private static final int BINARY_BASE = 2;
    private static final int DECIMAL_MULTIPLIER = 10;

    private DecimalToBinary() {
	log.debug(">>> Entering DecimalToBinary()");
    }

    /**
     * Converts a decimal number to a binary number using a conventional algorithm.
     * @param decimalNumber the decimal number to convert
     * @return the binary representation of the decimal number
     */
    public static int convertUsingConventionalAlgorithm(int decimalNumber) {
		log.debug(">>> Entering convertUsingConventionalAlgorithm(decimalNumber={})", decimalNumber);
        int binaryNumber = 0;
        int position = 1;

        while (decimalNumber > 0) {
            int remainder = decimalNumber % BINARY_BASE;
            binaryNumber += remainder * position;
            position *= DECIMAL_MULTIPLIER;
            decimalNumber /= BINARY_BASE;
        }

		log.debug("<<< Exiting convertUsingConventionalAlgorithm(decimalNumber={})", decimalNumber);
        return binaryNumber;
    }

    /**
     * Converts a decimal number to a binary number using a bitwise algorithm.
     * @param decimalNumber the decimal number to convert
     * @return the binary representation of the decimal number
     */
    public static int convertUsingBitwiseAlgorithm(int decimalNumber) {
		log.debug(">>> Entering convertUsingBitwiseAlgorithm(decimalNumber={})", decimalNumber);
        int binaryNumber = 0;
        int position = 1;

        while (decimalNumber > 0) {
            int leastSignificantBit = decimalNumber & 1;
            binaryNumber += leastSignificantBit * position;
            position *= DECIMAL_MULTIPLIER;
            decimalNumber >>= 1;
        }
		log.debug("<<< Exiting convertUsingBitwiseAlgorithm(decimalNumber={})", decimalNumber);
        return binaryNumber;
    }
}
