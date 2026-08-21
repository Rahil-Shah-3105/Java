package com.thealgorithms.conversions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class provides a method to convert a decimal number to a hexadecimal string.
 */
final class DecimalToHexadecimal {
	private static final Logger log = LoggerFactory.getLogger(DecimalToHexadecimal.class);
    private static final int SIZE_OF_INT_IN_HALF_BYTES = 8;
    private static final int NUMBER_OF_BITS_IN_HALF_BYTE = 4;
    private static final int HALF_BYTE_MASK = 0x0F;
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private DecimalToHexadecimal() {
	log.debug(">>> Entering DecimalToHexadecimal()");
    }

    /**
     * Converts a decimal number to a hexadecimal string.
     * @param decimal the decimal number to convert
     * @return the hexadecimal representation of the decimal number
     */
    public static String decToHex(int decimal) {
		log.debug(">>> Entering decToHex(decimal={})", decimal);
        StringBuilder hexBuilder = new StringBuilder(SIZE_OF_INT_IN_HALF_BYTES);
        for (int i = SIZE_OF_INT_IN_HALF_BYTES - 1; i >= 0; --i) {
			log.debug("decToHex(decimal={}): hexBuilder → {}", decimal, hexBuilder);
            int currentHalfByte = decimal & HALF_BYTE_MASK;
            hexBuilder.insert(0, HEX_DIGITS[currentHalfByte]);
            decimal >>= NUMBER_OF_BITS_IN_HALF_BYTE;
        }
		log.debug("<<< Exiting decToHex(decimal={})", decimal);
        return removeLeadingZeros(hexBuilder.toString().toLowerCase());
    }

    private static String removeLeadingZeros(String str) {
		log.debug(">>> Entering removeLeadingZeros(str={})", str);
        if (str == null || str.isEmpty()) {
            return str;
        }

        int i = 0;
        while (i < str.length() && str.charAt(i) == '0') {
            i++;
        }

		log.debug("<<< Exiting removeLeadingZeros(str={})", str);
        return i == str.length() ? "0" : str.substring(i);
    }
}
