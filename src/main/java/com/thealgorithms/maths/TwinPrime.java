package com.thealgorithms.maths;
/*
 * Java program to find 'twin prime' of a prime number
 * Twin Prime: Twin prime of a number n is (n+2)
 * if and only if n & (n+2) are prime.
 * Wikipedia: https://en.wikipedia.org/wiki/Twin_prime
 *
 * Author: Akshay Dubey (https://github.com/itsAkshayDubey)
 *
 * */

import com.thealgorithms.maths.Prime.PrimeCheck;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TwinPrime {
	private static final Logger log = LoggerFactory.getLogger(TwinPrime.class);
    private TwinPrime() {
	log.debug(">>> Entering TwinPrime()");
    }

    /**
     * This method returns twin prime of the integer value passed as argument
     *
     * @param inputNumber Integer value of which twin prime is to be found
     * @return (number + 2) if number and (number + 2) are prime, -1 otherwise
     */
    static int getTwinPrime(int inputNumber) {
	log.debug(">>> Entering getTwinPrime(inputNumber={})", inputNumber);

        // if inputNumber and (inputNumber + 2) are both prime
        // then return (inputNumber + 2) as a result
        if (PrimeCheck.isPrime(inputNumber) && PrimeCheck.isPrime(inputNumber + 2)) {
		log.debug("<<< Exiting getTwinPrime(inputNumber={})", inputNumber);
            return inputNumber + 2;
        }
        // if any one from inputNumber and (inputNumber + 2) or if both of them are not prime
        // then return -1 as a result
        return -1;
    }
}
