package com.thealgorithms.maths;

import java.math.BigInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 * <a href="https://en.wikipedia.org/wiki/Automorphic_number">Automorphic Number</a>
 * A number is said to be an Automorphic, if it is present in the last digit(s)
 * of its square. Example- Let the number be 25, its square is 625. Since,
 * 25(The input number) is present in the last two digits of its square(625), it
 * is an Automorphic Number.
 */
public final class AutomorphicNumber {
	private static final Logger log = LoggerFactory.getLogger(AutomorphicNumber.class);
    private AutomorphicNumber() {
	log.debug(">>> Entering AutomorphicNumber()");
    }

    /**
     * A function to check if a number is Automorphic number or not
     *
     * @param n The number to be checked
     * @return {@code true} if {@code a} is Automorphic number, otherwise
     *         {@code false}
     */
    public static boolean isAutomorphic(long n) {
		log.debug(">>> Entering isAutomorphic(n={})", n);
        if (n < 0) {
            return false;
        }
        long square = n * n; // Calculating square of the number
        long t = n;
        long numberOfdigits = 0;
        while (t > 0) {
            numberOfdigits++; // Calculating number of digits in n
            t /= 10;
        }
        long lastDigits = square % (long) Math.pow(10, numberOfdigits); // Extracting last Digits of square
		log.debug("isAutomorphic(n={}): lastDigits → {}", n, lastDigits);
		log.debug("<<< Exiting isAutomorphic(n={})", n);
        return n == lastDigits;
    }

    /**
     * A function to check if a number is Automorphic number or not by using String functions
     *
     * @param n The number to be checked
     * @return {@code true} if {@code a} is Automorphic number, otherwise
     *         {@code false}
     */
    public static boolean isAutomorphic2(long n) {
		log.debug(">>> Entering isAutomorphic2(n={})", n);
        if (n < 0) {
            return false;
        }
        long square = n * n; // Calculating square of the number
		log.debug("<<< Exiting isAutomorphic2(n={})", n);
        return String.valueOf(square).endsWith(String.valueOf(n));
    }

    /**
     * A function to check if a number is Automorphic number or not by using BigInteger
     *
     * @param s The number in String to be checked
     * @return {@code true} if {@code a} is Automorphic number, otherwise
     *         {@code false}
     */
    public static boolean isAutomorphic3(String s) {
		log.debug(">>> Entering isAutomorphic3(s={})", s);
        BigInteger n = new BigInteger(s);
        if (n.signum() == -1) {
			log.debug("isAutomorphic3(s={}): n → {}", s, n);
            return false; // if number is negative, return false
        }
        BigInteger square = n.multiply(n); // Calculating square of the number
		log.debug("isAutomorphic3(s={}): square → {}", s, square);
		log.debug("<<< Exiting isAutomorphic3(s={})", s);
        return String.valueOf(square).endsWith(String.valueOf(n));
    }
}
