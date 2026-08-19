package com.thealgorithms.searches;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Given an integer x, find the square root of x. If x is not a perfect square,
 * then return floor(√x).
 * <p>
 * For example, if x = 5, The answer should be 2 which is the floor value of √5.
 * <p>
 * The approach that will be used for solving the above problem is not going to
 * be a straight forward Math.sqrt(). Instead we will be using Binary Search to
 * find the square root of a number in the most optimised way.
 *
 * @author sahil
 */
public final class SquareRootBinarySearch {
	private static final Logger log = LoggerFactory.getLogger(SquareRootBinarySearch.class);
    private SquareRootBinarySearch() {
	log.debug(">>> Entering SquareRootBinarySearch()");
    }

    /**
     * This function calculates the floor of square root of a number. We use
     * Binary Search algorithm to calculate the square root in a more optimised
     * way.
     *
     * @param num Number
     * @return answer
     */
    static long squareRoot(long num) {
		log.debug(">>> Entering squareRoot(num={})", num);
        if (num == 0 || num == 1) {
            return num;
        }
        long l = 1;
		log.debug("squareRoot(num={}): l → {}", num, l);
        long r = num;
		log.debug("squareRoot(num={}): r → {}", num, r);
        long ans = 0;
		log.debug("squareRoot(num={}): ans → {}", num, ans);
        while (l <= r) {
            long mid = l + (r - l) / 2;
			log.debug("squareRoot(num={}): mid → {}", num, mid);
            if (mid == num / mid) {
                return mid;
            } else if (mid < num / mid) {
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
		log.debug("<<< Exiting squareRoot(num={})", num);
        return ans;
    }
}
