package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * calculate Power using Recursion
 * @author Bama Charan Chhandogi (https://github.com/BamaCharanChhandogi)
 */

public final class PowerUsingRecursion {
	private static final Logger log = LoggerFactory.getLogger(PowerUsingRecursion.class);
    private PowerUsingRecursion() {
	log.debug(">>> Entering PowerUsingRecursion()");
    }

    public static double power(double base, int exponent) {
		log.debug(">>> Entering power(base={},exponent={})", base, exponent);
        // Base case: anything raised to the power of 0 is 1
        if (exponent == 0) {
		log.debug("<<< Exiting power(base={},exponent={})", base, exponent);
            return 1;
        }

        // Recursive case: base ^ exponent = base * base ^ (exponent - 1)
        // Recurse with a smaller exponent and multiply with base
        return base * power(base, exponent - 1);
    }
}
