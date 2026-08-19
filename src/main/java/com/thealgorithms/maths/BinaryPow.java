package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BinaryPow {
	private static final Logger log = LoggerFactory.getLogger(BinaryPow.class);
    private BinaryPow() {
	log.debug(">>> Entering BinaryPow()");
    }

    /**
     * Calculate a^p using binary exponentiation
     * [Binary-Exponentiation](https://cp-algorithms.com/algebra/binary-exp.html)
     *
     * @param a the base for exponentiation
     * @param p the exponent - must be greater than 0
     * @return a^p
     */
    public static int binPow(int a, int p) {
		log.debug(">>> Entering binPow(a={},p={})", a, p);
        int res = 1;
        while (p > 0) {
			log.debug("binPow(a={},p={}): res → {}", a, p, res);
            if ((p & 1) == 1) {
                res = res * a;
            }
            a = a * a;
            p >>>= 1;
        }
		log.debug("<<< Exiting binPow(a={},p={})", a, p);
        return res;
    }
}
