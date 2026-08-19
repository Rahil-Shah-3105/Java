package com.thealgorithms.conversions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class converts a Binary number to a Decimal number
 */
final class BinaryToDecimal {
	private static final Logger log = LoggerFactory.getLogger(BinaryToDecimal.class);
    private static final int BINARY_BASE = 2;

    private BinaryToDecimal() {
	log.debug(">>> Entering BinaryToDecimal()");
    }

    /**
     * Converts a binary number to its decimal equivalent.
     *
     * @param binaryNumber The binary number to convert.
     * @return The decimal equivalent of the binary number.
     * @throws IllegalArgumentException If the binary number contains digits other than 0 and 1.
     */
    public static long binaryToDecimal(long binaryNumber) {
		log.debug(">>> Entering binaryToDecimal(binaryNumber={})", binaryNumber);
        long decimalValue = 0;
        long power = 0;

        while (binaryNumber != 0) {
            long digit = binaryNumber % 10;
            if (digit > 1) {
				log.warn("Throwing IllegalArgumentException from binaryToDecimal(binaryNumber={})", binaryNumber);
                throw new IllegalArgumentException("Incorrect binary digit: " + digit);
            }
            decimalValue += (long) (digit * Math.pow(BINARY_BASE, power++));
            binaryNumber /= 10;
        }
		log.debug("<<< Exiting binaryToDecimal(binaryNumber={})", binaryNumber);
        return decimalValue;
    }

    /**
     * Converts a binary String to its decimal equivalent using bitwise operators.
     *
     * @param binary The binary number to convert.
     * @return The decimal equivalent of the binary number.
     * @throws IllegalArgumentException If the binary number contains digits other than 0 and 1.
     */
    public static long binaryStringToDecimal(String binary) {
		log.debug(">>> Entering binaryStringToDecimal(binary={})", binary);
        boolean isNegative = binary.charAt(0) == '-';
        if (isNegative) {
			log.debug("binaryStringToDecimal(binary={}): isNegative → {}", binary, isNegative);
            binary = binary.substring(1);
			log.debug("binaryStringToDecimal(binary={}): binary → {}", binary, binary);
        }

        long decimalValue = 0;
		log.debug("binaryStringToDecimal(binary={}): decimalValue → {}", binary, decimalValue);

        for (char bit : binary.toCharArray()) {
            if (bit != '0' && bit != '1') {
				log.warn("Throwing IllegalArgumentException from binaryStringToDecimal(binary={})", binary);
                throw new IllegalArgumentException("Incorrect binary digit: " + bit);
            }
            // shift left by 1 (multiply by 2) and add bit value
            decimalValue = (decimalValue << 1) | (bit - '0');
        }

		log.debug("<<< Exiting binaryStringToDecimal(binary={})", binary);
        return isNegative ? -decimalValue : decimalValue;
    }
}
