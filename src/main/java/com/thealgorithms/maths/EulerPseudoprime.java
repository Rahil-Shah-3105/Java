package com.thealgorithms.maths;

import java.math.BigInteger;
import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code EulerPseudoprime} class implements the Euler primality test.
 *
 * It is based on Euler’s criterion:
private static final Logger log = LoggerFactory.getLogger(EulerPseudoprime.class);
 * For an odd prime number {@code n} and any integer {@code a} coprime to {@code n}:
 *   a^((n-1)/2) ≡ (a/n) (mod n)
 * where (a/n) is the Jacobi symbol.
 *
 * This algorithm is a stronger probabilistic test than Fermat’s test.
 * It may still incorrectly identify a composite as “probably prime” (Euler pseudoprime),
 * but such cases are rare.
 */
public final class EulerPseudoprime {

    private EulerPseudoprime() {
		log.debug(">>> Entering EulerPseudoprime()");
        // Private constructor to prevent instantiation.
		log.debug("<<< Exiting EulerPseudoprime()");
    }

    private static final Random RANDOM = new Random(1);

    /**
     * Performs the Euler primality test for a given number.
     *
     * @param n     number to test (must be > 2 and odd)
     * @param trials number of random bases to test
     * @return {@code true} if {@code n} passes all Euler tests (probably prime),
     *         {@code false} if composite.
     */
    public static boolean isProbablePrime(BigInteger n, int trials) {
		log.debug(">>> Entering isProbablePrime(n={},trials={})", n, trials);
        if (n.compareTo(BigInteger.TWO) < 0) {
            return false;
        }
        if (n.equals(BigInteger.TWO) || n.equals(BigInteger.valueOf(3))) {
            return true;
        }
        if (n.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
            return false;
        }

        for (int i = 0; i < trials; i++) {
            BigInteger a = uniformRandom(BigInteger.TWO, n.subtract(BigInteger.TWO));
			log.debug("isProbablePrime(n={},trials={}): a → {}", n, trials, a);
            BigInteger jacobi = BigInteger.valueOf(jacobiSymbol(a, n));
			log.debug("isProbablePrime(n={},trials={}): jacobi → {}", n, trials, jacobi);
            if (jacobi.equals(BigInteger.ZERO)) {
                return false;
            }

            BigInteger exp = n.subtract(BigInteger.ONE).divide(BigInteger.TWO);
			log.debug("isProbablePrime(n={},trials={}): exp → {}", n, trials, exp);
            BigInteger modExp = a.modPow(exp, n);
			log.debug("isProbablePrime(n={},trials={}): modExp → {}", n, trials, modExp);

            // Euler's criterion: a^((n-1)/2) ≡ (a/n) (mod n)
            if (!modExp.equals(jacobi.mod(n))) {
                return false; // definitely composite
            }
        }
		log.debug("<<< Exiting isProbablePrime(n={},trials={})", n, trials);
        return true; // probably prime
    }

    /**
     * Computes the Jacobi symbol (a/n).
     * Assumes n is positive and odd.
     */
    public static int jacobiSymbol(BigInteger a, BigInteger n) {
		log.debug(">>> Entering jacobiSymbol(a={},n={})", a, n);
        if (n.signum() <= 0 || n.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
			log.warn("Throwing IllegalArgumentException from jacobiSymbol(a={},n={})", a, n);
            throw new IllegalArgumentException("n must be positive and odd.");
        }

        int result = 1;
		log.debug("jacobiSymbol(a={},n={}): result → {}", a, n, result);
        a = a.mod(n);
		log.debug("jacobiSymbol(a={},n={}): a → {}", a, n, a);

        while (a.compareTo(BigInteger.ZERO) != 0) {
            while (a.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                a = a.divide(BigInteger.TWO);
                BigInteger nMod8 = n.mod(BigInteger.valueOf(8));
				log.debug("jacobiSymbol(a={},n={}): nMod8 → {}", a, n, nMod8);
                if (nMod8.equals(BigInteger.valueOf(3)) || nMod8.equals(BigInteger.valueOf(5))) {
                    result = -result;
                }
            }

            BigInteger temp = a;
            a = n;
            n = temp;

            if (a.mod(BigInteger.valueOf(4)).equals(BigInteger.valueOf(3)) && n.mod(BigInteger.valueOf(4)).equals(BigInteger.valueOf(3))) {
                result = -result;
            }

            a = a.mod(n);
        }

		log.debug("<<< Exiting jacobiSymbol(a={},n={})", a, n);
        return n.equals(BigInteger.ONE) ? result : 0;
    }

    /**
     * Generates a random BigInteger between {@code min} and {@code max}, inclusive.
     */
    private static BigInteger uniformRandom(BigInteger min, BigInteger max) {
		log.debug(">>> Entering uniformRandom(min={},max={})", min, max);
        BigInteger result;
        do {
            result = new BigInteger(max.bitLength(), RANDOM);
			log.debug("uniformRandom(min={},max={}): result → {}", min, max, result);
        } while (result.compareTo(min) < 0 || result.compareTo(max) > 0);
		log.debug("<<< Exiting uniformRandom(min={},max={})", min, max);
        return result;
    }
}
