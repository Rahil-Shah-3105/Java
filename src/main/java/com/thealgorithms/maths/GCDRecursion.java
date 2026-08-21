package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author https://github.com/shellhub/
 */
public final class GCDRecursion {
	private static final Logger log = LoggerFactory.getLogger(GCDRecursion.class);
    private GCDRecursion() {
	log.debug(">>> Entering GCDRecursion()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        System.out.println(gcd(20, 15));
        /* output: 5 */
        System.out.println(gcd(10, 8));
        /* output: 2 */
        System.out.println(gcd(gcd(10, 5), gcd(5, 10)));
        /* output: 5 */
		log.debug("<<< Exiting main(args={})", args);
    }

    /**
     * get greatest common divisor
     *
     * @param a the first number
     * @param b the second number
     * @return gcd
     */
    public static int gcd(int a, int b) {
		log.debug(">>> Entering gcd(a={},b={})", a, b);
        if (a < 0 || b < 0) {
			log.warn("Throwing ArithmeticException from gcd(a={},b={})", a, b);
            throw new ArithmeticException();
        }

        if (a == 0 || b == 0) {
            return Math.abs(a - b);
        }

        if (a % b == 0) {
            return b;
        } else {
			log.debug("<<< Exiting gcd(a={},b={})", a, b);
            return gcd(b, a % b);
        }
    }
}
