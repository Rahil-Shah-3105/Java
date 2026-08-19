package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*
 * Java program for Binomial Coefficients
 * Binomial Coefficients: A binomial coefficient C(n,k) gives number ways
 * in which k objects can be chosen from n objects.
 * Wikipedia: https://en.wikipedia.org/wiki/Binomial_coefficient
 *
 * Author: Akshay Dubey (https://github.com/itsAkshayDubey)
 *
 * */

public final class BinomialCoefficient {
	private static final Logger log = LoggerFactory.getLogger(BinomialCoefficient.class);
    private BinomialCoefficient() {
	log.debug(">>> Entering BinomialCoefficient()");
    }

    /**
     * This method returns the number of ways in which k objects can be chosen from n objects
     *
     * @param totalObjects    Total number of objects
     * @param numberOfObjects Number of objects to be chosen from total_objects
     * @return number of ways in which no_of_objects objects can be chosen from total_objects
     *     objects
     */

    public static int binomialCoefficient(int totalObjects, int numberOfObjects) {
		log.debug(">>> Entering binomialCoefficient(totalObjects={},numberOfObjects={})", totalObjects, numberOfObjects);
        // Base Case
        if (numberOfObjects > totalObjects) {
            return 0;
        }

        // Base Case
        if (numberOfObjects == 0 || numberOfObjects == totalObjects) {
		log.debug("<<< Exiting binomialCoefficient(totalObjects={},numberOfObjects={})", totalObjects, numberOfObjects);
            return 1;
        }

        // Recursive Call
        return (binomialCoefficient(totalObjects - 1, numberOfObjects - 1) + binomialCoefficient(totalObjects - 1, numberOfObjects));
    }
}
