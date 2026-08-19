package com.thealgorithms.conversions;

import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 A Java-based utility for converting numeric values into their English word
 representations. Whether you need to convert a small number, a large number
 with millions and billions, or even a number with decimal places, this utility
 has you covered.
 *
 */
public final class NumberToWords {
private static final Logger log = LoggerFactory.getLogger(NumberToWords.class);

    private NumberToWords() {
	log.debug(">>> Entering NumberToWords()");
    }

    private static final String[] UNITS = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};

    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

    private static final String[] POWERS = {"", "Thousand", "Million", "Billion", "Trillion"};

    private static final String ZERO = "Zero";
    private static final String POINT = " Point";
    private static final String NEGATIVE = "Negative ";

    public static String convert(BigDecimal number) {
		log.debug(">>> Entering convert(number={})", number);
        if (number == null) {
            return "Invalid Input";
        }

        // Check for negative sign
        boolean isNegative = number.signum() < 0;
		log.debug("convert(number={}): isNegative → {}", number, isNegative);

        // Split the number into whole and fractional parts
        BigDecimal[] parts = number.abs().divideAndRemainder(BigDecimal.ONE);
        BigDecimal wholePart = parts[0]; // Keep whole part as BigDecimal
        String fractionalPartStr = parts[1].compareTo(BigDecimal.ZERO) > 0 ? parts[1].toPlainString().substring(2) : ""; // Get fractional part only if it exists
		log.debug("convert(number={}): fractionalPartStr → {}", number, fractionalPartStr);

        // Convert whole part to words
        StringBuilder result = new StringBuilder();
		log.debug("convert(number={}): result → {}", number, result);
        if (isNegative) {
            result.append(NEGATIVE);
        }
        result.append(convertWholeNumberToWords(wholePart));

        // Convert fractional part to words
        if (!fractionalPartStr.isEmpty()) {
            result.append(POINT);
            for (char digit : fractionalPartStr.toCharArray()) {
                int digitValue = Character.getNumericValue(digit);
				log.debug("convert(number={}): digitValue → {}", number, digitValue);
                result.append(" ").append(digitValue == 0 ? ZERO : UNITS[digitValue]);
            }
        }

		log.debug("<<< Exiting convert(number={})", number);
        return result.toString().trim();
    }

    private static String convertWholeNumberToWords(BigDecimal number) {
		log.debug(">>> Entering convertWholeNumberToWords(number={})", number);
        if (number.compareTo(BigDecimal.ZERO) == 0) {
            return ZERO;
        }

        StringBuilder words = new StringBuilder();
		log.debug("convertWholeNumberToWords(number={}): words → {}", number, words);
        int power = 0;

        while (number.compareTo(BigDecimal.ZERO) > 0) {
            // Get the last three digits
            BigDecimal[] divisionResult = number.divideAndRemainder(BigDecimal.valueOf(1000));
            int chunk = divisionResult[1].intValue();
			log.debug("convertWholeNumberToWords(number={}): chunk → {}", number, chunk);

            if (chunk > 0) {
                String chunkWords = convertChunk(chunk);
				log.debug("convertWholeNumberToWords(number={}): chunkWords → {}", number, chunkWords);
                if (power > 0) {
                    words.insert(0, POWERS[power] + " ");
                }
                words.insert(0, chunkWords + " ");
            }

            number = divisionResult[0]; // Continue with the remaining part
            power++;
        }

		log.debug("<<< Exiting convertWholeNumberToWords(number={})", number);
        return words.toString().trim();
    }

    private static String convertChunk(int number) {
		log.debug(">>> Entering convertChunk(number={})", number);
        String chunkWords;

        if (number < 20) {
            chunkWords = UNITS[number];
        } else if (number < 100) {
            chunkWords = TENS[number / 10] + (number % 10 > 0 ? " " + UNITS[number % 10] : "");
			log.debug("convertChunk(number={}): chunkWords → {}", number, chunkWords);
        } else {
            chunkWords = UNITS[number / 100] + " Hundred" + (number % 100 > 0 ? " " + convertChunk(number % 100) : "");
        }

		log.debug("<<< Exiting convertChunk(number={})", number);
        return chunkWords;
    }
}
