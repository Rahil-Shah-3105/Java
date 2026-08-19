//        Given two integers dividend and divisor, divide two integers without using multiplication,
//        division, and mod operator.
//
//        The integer division should truncate toward zero, which means losing its fractional part.
//        For example, 8.345 would be truncated to 8, and -2.7335 would be truncated to -2. My
//        method used Long Division, here is the source
//        "https://en.wikipedia.org/wiki/Long_division"

package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LongDivision {
	private static final Logger log = LoggerFactory.getLogger(LongDivision.class);
    private LongDivision() {
	log.debug(">>> Entering LongDivision()");
    }
    public static int divide(int dividend, int divisor) {
		log.debug(">>> Entering divide(dividend={},divisor={})", dividend, divisor);
        long newDividend1 = dividend;
        long newDivisor1 = divisor;
		log.debug("divide(dividend={},divisor={}): newDivisor1 → {}", dividend, divisor, newDivisor1);
		log.debug("divide(dividend={},divisor={}): newDividend1 → {}", dividend, divisor, newDividend1);

        if (divisor == 0) {
            return 0;
        }
        if (dividend < 0) {
            newDividend1 = newDividend1 * -1;
        }
        if (divisor < 0) {
            newDivisor1 = newDivisor1 * -1;
        }

        if (dividend == 0 || newDividend1 < newDivisor1) {
            return 0;
        }

        StringBuilder answer = new StringBuilder();
		log.debug("divide(dividend={},divisor={}): answer → {}", dividend, divisor, answer);

        String dividendString = "" + newDividend1;
		log.debug("divide(dividend={},divisor={}): dividendString → {}", dividend, divisor, dividendString);
        int lastIndex = 0;

        String remainder = "";
		log.debug("divide(dividend={},divisor={}): remainder → {}", dividend, divisor, remainder);

        for (int i = 0; i < dividendString.length(); i++) {
            String partV1 = remainder + "" + dividendString.substring(lastIndex, i + 1);
			log.debug("divide(dividend={},divisor={}): partV1 → {}", dividend, divisor, partV1);
            long part1 = Long.parseLong(partV1);
			log.debug("divide(dividend={},divisor={}): part1 → {}", dividend, divisor, part1);
            if (part1 > newDivisor1) {
                int quotient = 0;
                while (part1 >= newDivisor1) {
                    part1 = part1 - newDivisor1;
                    quotient++;
                }
                answer.append(quotient);
            } else if (part1 == newDivisor1) {
                int quotient = 0;
                while (part1 >= newDivisor1) {
                    part1 = part1 - newDivisor1;
                    quotient++;
                }
                answer.append(quotient);
            } else if (part1 == 0) {
                answer.append(0);
            } else if (part1 < newDivisor1) {
                answer.append(0);
            }
            if (!(part1 == 0)) {
                remainder = String.valueOf(part1);
            } else {
                remainder = "";
            }

            lastIndex++;
        }

        if ((dividend < 0 && divisor > 0) || (dividend > 0 && divisor < 0)) {
            try {
                return Integer.parseInt(answer.toString()) * (-1);
            } catch (NumberFormatException e) {
				log.error("Exception in divide(dividend={},divisor={}): {}", dividend, divisor, e.getMessage(), e);
                return -2147483648;
            }
        }
        try {
            return Integer.parseInt(answer.toString());
        } catch (NumberFormatException e) {
			log.debug("<<< Exiting divide(dividend={},divisor={})", dividend, divisor);
            return 2147483647;
        }
    }
}
