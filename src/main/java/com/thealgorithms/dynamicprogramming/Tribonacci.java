package com.thealgorithms.dynamicprogramming;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code Tribonacci} class provides a method to compute the n-th number in the Tribonacci sequence.
 * N-th Tribonacci Number - https://leetcode.com/problems/n-th-tribonacci-number/description/
 */
public final class Tribonacci {
	private static final Logger log = LoggerFactory.getLogger(Tribonacci.class);
    private Tribonacci() {
	log.debug(">>> Entering Tribonacci()");
    }

    /**
     * Computes the n-th Tribonacci number.
     *
     * @param n the index of the Tribonacci number to compute
     * @return the n-th Tribonacci number
     */
    public static int compute(int n) {
		log.debug(">>> Entering compute(n={})", n);
        if (n == 0) {
            return 0;
        }
        if (n == 1 || n == 2) {
            return 1;
        }

        int first = 0;
		log.debug("compute(n={}): first → {}", n, first);
        int second = 1;
		log.debug("compute(n={}): second → {}", n, second);
        int third = 1;
		log.debug("compute(n={}): third → {}", n, third);

        for (int i = 3; i <= n; i++) {
            int next = first + second + third;
            first = second;
            second = third;
            third = next;
        }

		log.debug("<<< Exiting compute(n={})", n);
        return third;
    }
}
