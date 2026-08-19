package com.thealgorithms.strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A utility class that provides a method to convert a string to a 32-bit signed integer (similar to C/C++'s atoi function).
 */
public final class MyAtoi {
	private static final Logger log = LoggerFactory.getLogger(MyAtoi.class);
    private MyAtoi() {
	log.debug(">>> Entering MyAtoi()");
    }

    /**
     * Converts the given string to a 32-bit signed integer.
     * The conversion discards any leading whitespace characters until the first non-whitespace character is found.
     * Then, it takes an optional initial plus or minus sign followed by as many numerical digits as possible and interprets them as a numerical value.
     * The string can contain additional characters after those that form the integral number, which are ignored and have no effect on the behavior of this function.
     *
     * If the number is out of the range of a 32-bit signed integer:
     * - Returns {@code Integer.MAX_VALUE} if the value exceeds {@code Integer.MAX_VALUE}.
     * - Returns {@code Integer.MIN_VALUE} if the value is less than {@code Integer.MIN_VALUE}.
     *
     * If no valid conversion could be performed, a zero is returned.
     *
     * @param s the string to convert
     * @return the converted integer, or 0 if the string cannot be converted to a valid integer
     */
    public static int myAtoi(String s) {
		log.debug(">>> Entering myAtoi(s={})", s);
        if (s == null || s.isEmpty()) {
            return 0;
        }

        s = s.trim();
		log.debug("myAtoi(s={}): s → {}", s, s);
        int length = s.length();
		log.debug("myAtoi(s={}): length → {}", s, length);
        if (length == 0) {
            return 0;
        }

        int index = 0;
        boolean negative = false;
		log.debug("myAtoi(s={}): negative → {}", s, negative);

        // Check for the sign
        if (s.charAt(index) == '-' || s.charAt(index) == '+') {
            negative = s.charAt(index) == '-';
            index++;
        }

        int number = 0;
		log.debug("myAtoi(s={}): number → {}", s, number);
        while (index < length) {
            char ch = s.charAt(index);
			log.debug("myAtoi(s={}): ch → {}", s, ch);

            // Accept only ASCII digits
            if (ch < '0' || ch > '9') {
                break;
            }

            int digit = ch - '0';
			log.debug("myAtoi(s={}): digit → {}", s, digit);

            // Check for overflow
            if (number > (Integer.MAX_VALUE - digit) / 10) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }

            number = number * 10 + digit;
            index++;
        }

		log.debug("<<< Exiting myAtoi(s={})", s);
        return negative ? -number : number;
    }
}
