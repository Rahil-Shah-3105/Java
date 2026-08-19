package com.thealgorithms.greedyalgorithms;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class to represent a fraction as a sum of unique unit fractions.
 * Example:
private static final Logger log = LoggerFactory.getLogger(EgyptianFraction.class);
 * 2/3 = 1/2 + 1/6
 * 3/10 = 1/4 + 1/20
 *
 * @author Hardvan
 */
public final class EgyptianFraction {
    private EgyptianFraction() {
	log.debug(">>> Entering EgyptianFraction()");
    }

    /**
     * Calculates the Egyptian Fraction representation of a given fraction.
     *
     * @param numerator   the numerator of the fraction
     * @param denominator the denominator of the fraction
     * @return List of unit fractions represented as strings "1/x"
     */
    public static List<String> getEgyptianFraction(int numerator, int denominator) {
		log.debug(">>> Entering getEgyptianFraction(numerator={},denominator={})", numerator, denominator);
        List<String> result = new ArrayList<>();
        while (numerator != 0) {
			log.debug("getEgyptianFraction(numerator={},denominator={}): result → {}", numerator, denominator, result);
            int x = (int) Math.ceil((double) denominator / numerator);
			log.debug("getEgyptianFraction(numerator={},denominator={}): x → {}", numerator, denominator, x);
            result.add("1/" + x);
            numerator = numerator * x - denominator;
            denominator = denominator * x;
        }
		log.debug("<<< Exiting getEgyptianFraction(numerator={},denominator={})", numerator, denominator);
        return result;
    }
}
