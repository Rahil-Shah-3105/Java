package com.thealgorithms.maths;

import java.util.function.BiPredicate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SecondMinMax {
private static final Logger log = LoggerFactory.getLogger(SecondMinMax.class);

    /**
     * Utility class for finding second maximum or minimum based on BiPredicate
     * @exception IllegalArgumentException => if input array is of length less than 2 also if all elements are same
     * @return the second minimum / maximum value from the input array
     * @author Bharath Sanjeevi ( https://github.com/BharathSanjeeviT )
     */

    private SecondMinMax() {
	log.debug(">>> Entering SecondMinMax()");
    }

    private static int secondBest(final int[] arr, final int initialVal, final BiPredicate<Integer, Integer> isBetter) {
		log.debug(">>> Entering secondBest(arr={},initialVal={},isBetter={})", arr, initialVal, isBetter);
        checkInput(arr);
        int best = initialVal;
		log.debug("secondBest(arr={},initialVal={},isBetter={}): best → {}", arr, initialVal, isBetter, best);
        int secBest = initialVal;
		log.debug("secondBest(arr={},initialVal={},isBetter={}): secBest → {}", arr, initialVal, isBetter, secBest);
        for (final int num : arr) {
            if (isBetter.test(num, best)) {
                secBest = best;
                best = num;
            } else if ((isBetter.test(num, secBest)) && (num != best)) {
                secBest = num;
            }
        }
        checkOutput(secBest, initialVal);
		log.debug("<<< Exiting secondBest(arr={},initialVal={},isBetter={})", arr, initialVal, isBetter);
        return secBest;
    }

    /**
     * @brief Finds the Second minimum / maximum value from the array
     * @param arr the input array
     * @exception IllegalArgumentException => if input array is of length less than 2 also if all elements are same
     * @return the second minimum / maximum value from the input array
     * @author Bharath Sanjeevi ( https://github.com/BharathSanjeeviT )
     */

    public static int findSecondMin(final int[] arr) {
		log.debug(">>> Entering findSecondMin(arr={})", arr);
		log.debug("<<< Exiting findSecondMin(arr={})", arr);
        return secondBest(arr, Integer.MAX_VALUE, (a, b) -> a < b);
    }

    public static int findSecondMax(final int[] arr) {
		log.debug(">>> Entering findSecondMax(arr={})", arr);
		log.debug("<<< Exiting findSecondMax(arr={})", arr);
        return secondBest(arr, Integer.MIN_VALUE, (a, b) -> a > b);
    }

    private static void checkInput(final int[] arr) {
		log.debug(">>> Entering checkInput(arr={})", arr);
        if (arr.length < 2) {
			log.warn("Throwing IllegalArgumentException from checkInput(arr={})", arr);
		log.debug("<<< Exiting checkInput(arr={})", arr);
            throw new IllegalArgumentException("Input array must have length of at least two");
        }
    }

    private static void checkOutput(final int secNum, final int initialVal) {
		log.debug(">>> Entering checkOutput(secNum={},initialVal={})", secNum, initialVal);
        if (secNum == initialVal) {
			log.warn("Throwing IllegalArgumentException from checkOutput(secNum={},initialVal={})", secNum, initialVal);
		log.debug("<<< Exiting checkOutput(secNum={},initialVal={})", secNum, initialVal);
            throw new IllegalArgumentException("Input array should have at least 2 distinct elements");
        }
    }
}
