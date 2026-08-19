package com.thealgorithms.sorts;

import com.thealgorithms.maths.NumberOfDigits;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class provides an implementation of the radix sort algorithm.
 * It sorts an array of nonnegative integers in increasing order.
 */
public final class RadixSort {
	private static final Logger log = LoggerFactory.getLogger(RadixSort.class);
    private static final int BASE = 10;

    private RadixSort() {
	log.debug(">>> Entering RadixSort()");
    }

    /**
     * Sorts an array of nonnegative integers using the radix sort algorithm.
     *
     * @param array the array to be sorted
     * @return the sorted array
     * @throws IllegalArgumentException if any negative integers are found
     */
    public static int[] sort(int[] array) {
		log.debug(">>> Entering sort(array={})", array);
        if (array.length == 0) {
            return array;
        }

        checkForNegativeInput(array);
        radixSort(array);
		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    /**
     * Checks if the array contains any negative integers.
     *
     * @param array the array to be checked
     * @throws IllegalArgumentException if any negative integers are found
     */
    private static void checkForNegativeInput(int[] array) {
		log.debug(">>> Entering checkForNegativeInput(array={})", array);
        for (int number : array) {
            if (number < 0) {
				log.warn("Throwing IllegalArgumentException from checkForNegativeInput(array={})", array);
                throw new IllegalArgumentException("Array contains non-positive integers.");
            }
        }
		log.debug("<<< Exiting checkForNegativeInput(array={})", array);
    }

    private static void radixSort(int[] array) {
		log.debug(">>> Entering radixSort(array={})", array);
        final int max = Arrays.stream(array).max().getAsInt();
        for (int i = 0, exp = 1; i < NumberOfDigits.numberOfDigits(max); i++, exp *= BASE) {
			log.debug("radixSort(array={}): max → {}", array, max);
            countingSortByDigit(array, exp);
        }
		log.debug("<<< Exiting radixSort(array={})", array);
    }

    /**
     * A utility method to perform counting sort of array[] according to the digit represented by exp.
     *
     * @param array the array to be sorted
     * @param exp   the exponent representing the current digit position
     */
    private static void countingSortByDigit(int[] array, int exp) {
		log.debug(">>> Entering countingSortByDigit(array={},exp={})", array, exp);
        int[] count = countDigits(array, exp);
        accumulateCounts(count);
        int[] output = buildOutput(array, exp, count);
        copyOutput(array, output);
		log.debug("<<< Exiting countingSortByDigit(array={},exp={})", array, exp);
    }

    private static int[] countDigits(int[] array, int exp) {
		log.debug(">>> Entering countDigits(array={},exp={})", array, exp);
        int[] count = new int[BASE];
        for (int i = 0; i < array.length; i++) {
            count[getDigit(array[i], exp)]++;
        }
		log.debug("<<< Exiting countDigits(array={},exp={})", array, exp);
        return count;
    }

    private static int getDigit(int number, int position) {
		log.debug(">>> Entering getDigit(number={},position={})", number, position);
		log.debug("<<< Exiting getDigit(number={},position={})", number, position);
        return (number / position) % BASE;
    }

    private static void accumulateCounts(int[] count) {
		log.debug(">>> Entering accumulateCounts(count={})", count);
        for (int i = 1; i < BASE; i++) {
            count[i] += count[i - 1];
        }
		log.debug("<<< Exiting accumulateCounts(count={})", count);
    }

    private static int[] buildOutput(int[] array, int exp, int[] count) {
		log.debug(">>> Entering buildOutput(array={},exp={},count={})", array, exp, count);
        int[] output = new int[array.length];
        for (int i = array.length - 1; i >= 0; i--) {
            int digit = getDigit(array[i], exp);
			log.debug("buildOutput(array={},exp={},count={}): digit → {}", array, exp, count, digit);
            output[count[digit] - 1] = array[i];
            count[digit]--;
        }
		log.debug("<<< Exiting buildOutput(array={},exp={},count={})", array, exp, count);
        return output;
    }

    private static void copyOutput(int[] array, int[] output) {
		log.debug(">>> Entering copyOutput(array={},output={})", array, output);
        System.arraycopy(output, 0, array, 0, array.length);
		log.debug("<<< Exiting copyOutput(array={},output={})", array, output);
    }
}
