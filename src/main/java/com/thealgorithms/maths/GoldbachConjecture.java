package com.thealgorithms.maths;

import static com.thealgorithms.maths.Prime.PrimeCheck.isPrime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This is a representation of the unsolved problem of Goldbach's Projection, according to which every
 * even natural number greater than 2 can be written as the sum of 2 prime numbers
 * More info: https://en.wikipedia.org/wiki/Goldbach%27s_conjecture
 * @author Vasilis Sarantidis (https://github.com/BILLSARAN)
 */

public final class GoldbachConjecture {
	private static final Logger log = LoggerFactory.getLogger(GoldbachConjecture.class);
    private GoldbachConjecture() {
	log.debug(">>> Entering GoldbachConjecture()");
    }
    public record Result(int number1, int number2) {
    }

    public static Result getPrimeSum(int number) {
		log.debug(">>> Entering getPrimeSum(number={})", number);
        if (number <= 2 || number % 2 != 0) {
			log.warn("Throwing IllegalArgumentException from getPrimeSum(number={})", number);
            throw new IllegalArgumentException("Number must be even and greater than 2.");
        }

        for (int i = 0; i <= number / 2; i++) {
            if (isPrime(i) && isPrime(number - i)) {
                return new Result(i, number - i);
            }
        }
		log.warn("Throwing IllegalStateException from getPrimeSum(number={})", number);
		log.debug("<<< Exiting getPrimeSum(number={})", number);
        throw new IllegalStateException("No valid prime sum found."); // Should not occur
    }
}
