package com.thealgorithms.maths;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <a href="https://en.wikipedia.org/wiki/Collatz_conjecture">...</a>
 */
public class CollatzConjecture {
private static final Logger log = LoggerFactory.getLogger(CollatzConjecture.class);

    /**
     * Calculate the next number of the sequence.
     *
     * @param n current number of the sequence
     * @return next number of the sequence
     */
    public int nextNumber(final int n) {
		log.debug(">>> Entering nextNumber(n={})", n);
        if (n % 2 == 0) {
		log.debug("<<< Exiting nextNumber(n={})", n);
            return n / 2;
        }
        return 3 * n + 1;
    }

    /**
     * Calculate the Collatz sequence of any natural number.
     *
     * @param firstNumber starting number of the sequence
     * @return sequence of the Collatz Conjecture
     */
    public List<Integer> collatzConjecture(int firstNumber) {
		log.debug(">>> Entering collatzConjecture(firstNumber={})", firstNumber);
        if (firstNumber < 1) {
			log.warn("Throwing IllegalArgumentException from collatzConjecture(firstNumber={})", firstNumber);
            throw new IllegalArgumentException("Must be a natural number");
        }
        ArrayList<Integer> result = new ArrayList<>();
		log.debug("collatzConjecture(firstNumber={}): result → {}", firstNumber, result);
        result.add(firstNumber);
        while (firstNumber != 1) {
            result.add(nextNumber(firstNumber));
            firstNumber = nextNumber(firstNumber);
			log.debug("collatzConjecture(firstNumber={}): firstNumber → {}", firstNumber, firstNumber);
        }
		log.debug("<<< Exiting collatzConjecture(firstNumber={})", firstNumber);
        return result;
    }
}
