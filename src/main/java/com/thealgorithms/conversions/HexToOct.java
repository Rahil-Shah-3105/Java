package com.thealgorithms.conversions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Converts any Hexadecimal Number to Octal
 *
 * @author Tanmay Joshi
 */
public final class HexToOct {
	private static final Logger log = LoggerFactory.getLogger(HexToOct.class);
    private HexToOct() {
	log.debug(">>> Entering HexToOct()");
    }

    /**
     * Converts a Hexadecimal number to a Decimal number.
     *
     * @param hex The Hexadecimal number as a String.
     * @return The Decimal equivalent as an integer.
     */
    public static int hexToDecimal(String hex) {
		log.debug(">>> Entering hexToDecimal(hex={})", hex);
        String hexDigits = "0123456789ABCDEF";
        hex = hex.toUpperCase();
		log.debug("hexToDecimal(hex={}): hex → {}", hex, hex);
        int decimalValue = 0;
		log.debug("hexToDecimal(hex={}): decimalValue → {}", hex, decimalValue);
		log.debug("hexToDecimal(hex={}): hexDigits → {}", hex, hexDigits);

        for (int i = 0; i < hex.length(); i++) {
            char hexChar = hex.charAt(i);
			log.debug("hexToDecimal(hex={}): hexChar → {}", hex, hexChar);
            int digitValue = hexDigits.indexOf(hexChar);
			log.debug("hexToDecimal(hex={}): digitValue → {}", hex, digitValue);
            decimalValue = 16 * decimalValue + digitValue;
        }

		log.debug("<<< Exiting hexToDecimal(hex={})", hex);
        return decimalValue;
    }

    /**
     * Converts a Decimal number to an Octal number.
     *
     * @param decimal The Decimal number as an integer.
     * @return The Octal equivalent as an integer.
     */
    public static int decimalToOctal(int decimal) {
		log.debug(">>> Entering decimalToOctal(decimal={})", decimal);
        int octalValue = 0;
        int placeValue = 1;

        while (decimal > 0) {
            int remainder = decimal % 8;
            octalValue += remainder * placeValue;
            decimal /= 8;
            placeValue *= 10;
        }

		log.debug("<<< Exiting decimalToOctal(decimal={})", decimal);
        return octalValue;
    }

    /**
     * Converts a Hexadecimal number to an Octal number.
     *
     * @param hex The Hexadecimal number as a String.
     * @return The Octal equivalent as an integer.
     */
    public static int hexToOctal(String hex) {
		log.debug(">>> Entering hexToOctal(hex={})", hex);
        int decimalValue = hexToDecimal(hex);
		log.debug("hexToOctal(hex={}): decimalValue → {}", hex, decimalValue);
		log.debug("<<< Exiting hexToOctal(hex={})", hex);
        return decimalToOctal(decimalValue);
    }
}
