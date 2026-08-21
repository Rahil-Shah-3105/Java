package com.thealgorithms.conversions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class for converting an Octal number to its Hexadecimal equivalent.
 *
 * @author Tanmay Joshi
 */
public final class OctalToHexadecimal {
	private static final Logger log = LoggerFactory.getLogger(OctalToHexadecimal.class);
    private static final int OCTAL_BASE = 8;
    private static final int HEX_BASE = 16;
    private static final String HEX_DIGITS = "0123456789ABCDEF";

    private OctalToHexadecimal() {
	log.debug(">>> Entering OctalToHexadecimal()");
    }

    /**
     * Converts an Octal number (as a string) to its Decimal equivalent.
     *
     * @param octalNumber The Octal number as a string
     * @return The Decimal equivalent of the Octal number
     * @throws IllegalArgumentException if the input contains invalid octal digits
     */
    public static int octalToDecimal(String octalNumber) {
		log.debug(">>> Entering octalToDecimal(octalNumber={})", octalNumber);
        if (octalNumber == null || octalNumber.isEmpty()) {
			log.warn("Throwing IllegalArgumentException from octalToDecimal(octalNumber={})", octalNumber);
            throw new IllegalArgumentException("Input cannot be null or empty");
        }

        int decimalValue = 0;
		log.debug("octalToDecimal(octalNumber={}): decimalValue → {}", octalNumber, decimalValue);
        for (int i = 0; i < octalNumber.length(); i++) {
            char currentChar = octalNumber.charAt(i);
			log.debug("octalToDecimal(octalNumber={}): currentChar → {}", octalNumber, currentChar);
            if (currentChar < '0' || currentChar > '7') {
                throw new IllegalArgumentException("Incorrect octal digit: " + currentChar);
            }
            int currentDigit = currentChar - '0';
			log.debug("octalToDecimal(octalNumber={}): currentDigit → {}", octalNumber, currentDigit);
            decimalValue = decimalValue * OCTAL_BASE + currentDigit;
        }

		log.debug("<<< Exiting octalToDecimal(octalNumber={})", octalNumber);
        return decimalValue;
    }

    /**
     * Converts a Decimal number to its Hexadecimal equivalent.
     *
     * @param decimalNumber The Decimal number
     * @return The Hexadecimal equivalent of the Decimal number
     */
    public static String decimalToHexadecimal(int decimalNumber) {
		log.debug(">>> Entering decimalToHexadecimal(decimalNumber={})", decimalNumber);
        if (decimalNumber == 0) {
            return "0";
        }

        StringBuilder hexValue = new StringBuilder();
		log.debug("decimalToHexadecimal(decimalNumber={}): hexValue → {}", decimalNumber, hexValue);
        while (decimalNumber > 0) {
            int digit = decimalNumber % HEX_BASE;
            hexValue.insert(0, HEX_DIGITS.charAt(digit));
            decimalNumber /= HEX_BASE;
        }

		log.debug("<<< Exiting decimalToHexadecimal(decimalNumber={})", decimalNumber);
        return hexValue.toString();
    }
}
