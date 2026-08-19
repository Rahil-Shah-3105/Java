package com.thealgorithms.others;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Gauss Legendre Algorithm ref
 * https://en.wikipedia.org/wiki/Gauss–Legendre_algorithm
 *
 * @author AKS1996
 */
public final class GaussLegendre {
	private static final Logger log = LoggerFactory.getLogger(GaussLegendre.class);
    private GaussLegendre() {
	log.debug(">>> Entering GaussLegendre()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        for (int i = 1; i <= 3; ++i) {
            System.out.println(pi(i));
        }
		log.debug("<<< Exiting main(args={})", args);
    }

    static double pi(int l) {
		log.debug(">>> Entering pi(l={})", l);
        /*
         * l: No of loops to run
         */

        double a = 1;
		log.debug("pi(l={}): a → {}", l, a);
        double b = Math.pow(2, -0.5);
		log.debug("pi(l={}): b → {}", l, b);
        double t = 0.25;
		log.debug("pi(l={}): t → {}", l, t);
        double p = 1;
		log.debug("pi(l={}): p → {}", l, p);
        for (int i = 0; i < l; ++i) {
            double[] temp = update(a, b, t, p);
            a = temp[0];
            b = temp[1];
            t = temp[2];
            p = temp[3];
        }

		log.debug("<<< Exiting pi(l={})", l);
        return Math.pow(a + b, 2) / (4 * t);
    }

    static double[] update(double a, double b, double t, double p) {
		log.debug(">>> Entering update(a={},b={},t={},p={})", a, b, t, p);
        double[] values = new double[4];
        values[0] = (a + b) / 2;
        values[1] = Math.sqrt(a * b);
        values[2] = t - p * Math.pow(a - values[0], 2);
        values[3] = 2 * p;

		log.debug("<<< Exiting update(a={},b={},t={},p={})", a, b, t, p);
        return values;
    }
}
