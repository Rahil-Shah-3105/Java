package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.SearchAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * FibonacciSearch is a search algorithm that finds the position of a target value in
 * a sorted array using Fibonacci numbers.
 *
 * <p>
 * The time complexity for this search algorithm is O(log n).
 * The space complexity for this search algorithm is O(1).
 * </p>
 *
 * <p>
 * Note: This algorithm requires that the input array be sorted.
 * </p>
 */
@SuppressWarnings({"rawtypes", "unchecked"})
public class FibonacciSearch implements SearchAlgorithm {
private static final Logger log = LoggerFactory.getLogger(FibonacciSearch.class);

    /**
     * Finds the index of the specified key in a sorted array using Fibonacci search.
     *
     * @param array The sorted array to search.
     * @param key The element to search for.
     * @param <T> The type of the elements in the array, which must be comparable.
     * @throws IllegalArgumentException if the input array is not sorted or empty, or if the key is null.
     * @return The index of the key if found, otherwise -1.
     */
    @Override
    public <T extends Comparable<T>> int find(T[] array, T key) {
		log.debug(">>> Entering find(array={},key={})", array, key);
        if (array.length == 0) {
			log.warn("Throwing IllegalArgumentException from find(array={},key={})", array, key);
            throw new IllegalArgumentException("Input array must not be empty.");
        }
        if (!isSorted(array)) {
            throw new IllegalArgumentException("Input array must be sorted.");
        }
        if (key == null) {
            throw new IllegalArgumentException("Key must not be null.");
        }

        int fibMinus1 = 1;
		log.debug("find(array={},key={}): fibMinus1 → {}", array, key, fibMinus1);
        int fibMinus2 = 0;
		log.debug("find(array={},key={}): fibMinus2 → {}", array, key, fibMinus2);
        int fibNumber = fibMinus1 + fibMinus2;
		log.debug("find(array={},key={}): fibNumber → {}", array, key, fibNumber);
        int n = array.length;

        while (fibNumber < n) {
            fibMinus2 = fibMinus1;
            fibMinus1 = fibNumber;
            fibNumber = fibMinus2 + fibMinus1;
        }

        int offset = -1;
		log.debug("find(array={},key={}): offset → {}", array, key, offset);

        while (fibNumber > 1) {
            int i = Math.min(offset + fibMinus2, n - 1);

            if (array[i].compareTo(key) < 0) {
                fibNumber = fibMinus1;
                fibMinus1 = fibMinus2;
                fibMinus2 = fibNumber - fibMinus1;
                offset = i;
            } else if (array[i].compareTo(key) > 0) {
                fibNumber = fibMinus2;
                fibMinus1 = fibMinus1 - fibMinus2;
                fibMinus2 = fibNumber - fibMinus1;
            } else {
                return i;
            }
        }

        if (fibMinus1 == 1 && offset + 1 < n && array[offset + 1].compareTo(key) == 0) {
		log.debug("<<< Exiting find(array={},key={})", array, key);
            return offset + 1;
        }

        return -1;
    }

    private boolean isSorted(Comparable[] array) {
		log.debug(">>> Entering isSorted(array={})", array);
        for (int i = 1; i < array.length; i++) {
            if (array[i - 1].compareTo(array[i]) > 0) {
                return false;
            }
        }
		log.debug("<<< Exiting isSorted(array={})", array);
        return true;
    }
}
