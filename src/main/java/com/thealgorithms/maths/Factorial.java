package com.thealgorithms.maths;

import java.math.BigInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Factorial {
	private static final Logger log = LoggerFactory.getLogger(Factorial.class);
    private Factorial() {
	log.debug(">>> Entering Factorial()");
    }

    public static BigInteger factorial(int n) {
		log.debug(">>> Entering factorial(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from factorial(n={})", n);
            throw new IllegalArgumentException("Input number cannot be negative");
        }
        BigInteger result = BigInteger.ONE;
		log.debug("factorial(n={}): result → {}", n, result);
        for (int i = 1; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
		log.debug("<<< Exiting factorial(n={})", n);
        return result;
    }
}
