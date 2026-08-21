package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ParseInteger {
	private static final Logger log = LoggerFactory.getLogger(ParseInteger.class);
    private ParseInteger() {
	log.debug(">>> Entering ParseInteger()");
    }

    private static void checkInput(final String s) {
		log.debug(">>> Entering checkInput(s={})", s);
        if (s == null) {
			log.warn("Throwing NumberFormatException from checkInput(s={})", s);
            throw new NumberFormatException("Input parameter must not be null!");
        }
        if (s.isEmpty()) {
		log.debug("<<< Exiting checkInput(s={})", s);
            throw new NumberFormatException("Input parameter must not be empty!");
        }
    }

    private static void checkDigitAt(final String s, final int pos) {
		log.debug(">>> Entering checkDigitAt(s={},pos={})", s, pos);
        if (!Character.isDigit(s.charAt(pos))) {
			log.warn("Throwing NumberFormatException from checkDigitAt(s={},pos={})", s, pos);
		log.debug("<<< Exiting checkDigitAt(s={},pos={})", s, pos);
            throw new NumberFormatException("Input parameter of incorrect format: " + s);
        }
    }

    private static int digitToInt(final char digit) {
		log.debug(">>> Entering digitToInt(digit={})", digit);
		log.debug("<<< Exiting digitToInt(digit={})", digit);
        return digit - '0';
    }

    /**
     * Parse a string to integer
     *
     * @param s the string
     * @return the integer value represented by the argument in decimal.
     * @throws NumberFormatException if the {@code string} does not contain a
     *                               parsable integer.
     */
    public static int parseInt(final String s) {
		log.debug(">>> Entering parseInt(s={})", s);
        checkInput(s);

        final boolean isNegative = s.charAt(0) == '-';
		log.debug("parseInt(s={}): isNegative → {}", s, isNegative);
        final boolean isPositive = s.charAt(0) == '+';
		log.debug("parseInt(s={}): isPositive → {}", s, isPositive);
        int number = 0;
		log.debug("parseInt(s={}): number → {}", s, number);
        for (int i = isNegative || isPositive ? 1 : 0, length = s.length(); i < length; ++i) {
            checkDigitAt(s, i);
            number = number * 10 + digitToInt(s.charAt(i));
        }
		log.debug("<<< Exiting parseInt(s={})", s);
        return isNegative ? -number : number;
    }
}
