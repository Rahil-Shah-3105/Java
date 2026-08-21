package com.thealgorithms.maths.Prime;

/*
 * Authors:
 * (1) Aitor Fidalgo Sánchez (https://github.com/aitorfi)
 * (2) Akshay Dubey (https://github.com/itsAkshayDubey)
 */

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PrimeFactorization {
	private static final Logger log = LoggerFactory.getLogger(PrimeFactorization.class);
    private PrimeFactorization() {
	log.debug(">>> Entering PrimeFactorization()");
    }

    public static List<Integer> pfactors(int n) {
		log.debug(">>> Entering pfactors(n={})", n);
        List<Integer> primeFactors = new ArrayList<>();

		log.debug("pfactors(n={}): primeFactors → {}", n, primeFactors);
        if (n == 0) {
            return primeFactors;
        }

        while (n % 2 == 0) {
            primeFactors.add(2);
            n /= 2;
        }

        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            while (n % i == 0) {
                primeFactors.add(i);
                n /= i;
            }
        }

        if (n > 2) {
            primeFactors.add(n);
        }
		log.debug("<<< Exiting pfactors(n={})", n);
        return primeFactors;
    }
}
