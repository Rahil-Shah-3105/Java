package com.thealgorithms.conversions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Varun Upadhyay (<a href="https://github.com/varunu28">...</a>)
 */
public final class AnyBaseToDecimal {
	private static final Logger log = LoggerFactory.getLogger(AnyBaseToDecimal.class);
    private static final int CHAR_OFFSET_FOR_DIGIT = '0';
    private static final int CHAR_OFFSET_FOR_UPPERCASE = 'A' - 10;

    private AnyBaseToDecimal() {
	log.debug(">>> Entering AnyBaseToDecimal()");
    }

    /**
     * Convert any radix to a decimal number.
     *
     * @param input the string to be converted
     * @param radix the radix (base) of the input string
     * @return the decimal equivalent of the input string
     * @throws NumberFormatException if the input string or radix is invalid
     */
    public static int convertToDecimal(String input, int radix) {
		log.debug(">>> Entering convertToDecimal(input={},radix={})", input, radix);
        int result = 0;
        int power = 1;
		log.debug("convertToDecimal(input={},radix={}): result → {}", input, radix, result);

        for (int i = input.length() - 1; i >= 0; i--) {
            int digit = valOfChar(input.charAt(i));
			log.debug("convertToDecimal(input={},radix={}): digit → {}", input, radix, digit);
            if (digit >= radix) {
				log.warn("Throwing NumberFormatException from convertToDecimal(input={},radix={})", input, radix);
                throw new NumberFormatException("For input string: " + input);
            }
            result += digit * power;
            power *= radix;
        }
		log.debug("<<< Exiting convertToDecimal(input={},radix={})", input, radix);
        return result;
    }

    /**
     * Convert a character to its integer value.
     *
     * @param character the character to be converted
     * @return the integer value represented by the character
     * @throws NumberFormatException if the character is not an uppercase letter or a digit
     */
    private static int valOfChar(char character) {
		log.debug(">>> Entering valOfChar(character={})", character);
        if (Character.isDigit(character)) {
            return character - CHAR_OFFSET_FOR_DIGIT;
        } else if (Character.isUpperCase(character)) {
            return character - CHAR_OFFSET_FOR_UPPERCASE;
        } else {
			log.warn("Throwing NumberFormatException from valOfChar(character={})", character);
		log.debug("<<< Exiting valOfChar(character={})", character);
            throw new NumberFormatException("invalid character:" + character);
        }
    }
}
