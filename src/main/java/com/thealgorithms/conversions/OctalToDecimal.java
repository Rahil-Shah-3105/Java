package com.thealgorithms.conversions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class for converting an octal number to a decimal number. Octal numbers are based on 8, using digits from 0 to 7.
 *
 */
public final class OctalToDecimal {
	private static final Logger log = LoggerFactory.getLogger(OctalToDecimal.class);
    private static final int OCTAL_BASE = 8;

    private OctalToDecimal() {
	log.debug(">>> Entering OctalToDecimal()");
    }

    /**
     * Converts a given octal number (as a string) to its decimal representation.
     * If the input is not a valid octal number (i.e., contains characters other than 0-7),
     * the method throws an IllegalArgumentException.
     *
     * @param inputOctal The octal number as a string
     * @return The decimal equivalent of the octal number
     * @throws IllegalArgumentException if the input is not a valid octal number
     */
    public static int convertOctalToDecimal(String inputOctal) {
		log.debug(">>> Entering convertOctalToDecimal(inputOctal={})", inputOctal);
        if (inputOctal == null || inputOctal.isEmpty()) {
			log.warn("Throwing IllegalArgumentException from convertOctalToDecimal(inputOctal={})", inputOctal);
            throw new IllegalArgumentException("Input cannot be null or empty");
        }

        int decimalValue = 0;
		log.debug("convertOctalToDecimal(inputOctal={}): decimalValue → {}", inputOctal, decimalValue);

        for (int i = 0; i < inputOctal.length(); i++) {
            char currentChar = inputOctal.charAt(i);
			log.debug("convertOctalToDecimal(inputOctal={}): currentChar → {}", inputOctal, currentChar);

            if (currentChar < '0' || currentChar > '7') {
                throw new IllegalArgumentException("Incorrect input: Expecting an octal number (digits 0-7)");
            }

            int currentDigit = currentChar - '0';
			log.debug("convertOctalToDecimal(inputOctal={}): currentDigit → {}", inputOctal, currentDigit);
            decimalValue = decimalValue * OCTAL_BASE + currentDigit;
        }

		log.debug("<<< Exiting convertOctalToDecimal(inputOctal={})", inputOctal);
        return decimalValue;
    }
}
