package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PiNilakantha {
	private static final Logger log = LoggerFactory.getLogger(PiNilakantha.class);
    private PiNilakantha() {
	log.debug(">>> Entering PiNilakantha()");
    }

    // Calculates Pi using Nilakantha's infinite series
    // Method 2 in the following link explains the algorithm
    // https://en.scratch-wiki.info/wiki/Calculating_Pi
    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        assert calculatePi(0) == 3.0;
        assert calculatePi(10) > 3.0;
        assert calculatePi(100) < 4.0;

        System.out.println(calculatePi(500));
		log.debug("<<< Exiting main(args={})", args);
    }

    /**
     * @param iterations number of times the infinite series gets repeated Pi
     * get more accurate the higher the value of iterations is Values from 0 up
     * to 500 are allowed since double precision is not sufficient for more than
     * about 500 repetitions of this algorithm
     * @return the pi value of the calculation with a precision of x iteration
     */
    public static double calculatePi(int iterations) {
		log.debug(">>> Entering calculatePi(iterations={})", iterations);
        if (iterations < 0 || iterations > 500) {
			log.warn("Throwing IllegalArgumentException from calculatePi(iterations={})", iterations);
            throw new IllegalArgumentException("Please input Integer Number between 0 and 500");
        }

        double pi = 3;
		log.debug("calculatePi(iterations={}): pi → {}", iterations, pi);
        int divCounter = 2;

        for (int i = 0; i < iterations; i++) {
            if (i % 2 == 0) {
                pi = pi + 4.0 / (divCounter * (divCounter + 1) * (divCounter + 2));
            } else {
                pi = pi - 4.0 / (divCounter * (divCounter + 1) * (divCounter + 2));
            }

            divCounter += 2;
        }
		log.debug("<<< Exiting calculatePi(iterations={})", iterations);
        return pi;
    }
}
