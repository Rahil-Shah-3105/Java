package com.thealgorithms.sorts;

import java.util.Arrays;
import java.util.function.BiPredicate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * BitonicSort class implements the SortAlgorithm interface using the bitonic sort technique.
 */
public class BitonicSort implements SortAlgorithm {
	private static final Logger log = LoggerFactory.getLogger(BitonicSort.class);
    private enum Direction {
        DESCENDING,
        ASCENDING,
    }

    /**
     * Sorts the given array using the Bitonic Sort algorithm.
     *
     * @param <T> the type of elements in the array, which must implement the Comparable interface
     * @param array the array to be sorted
     * @return the sorted array
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        if (array == null) {
			log.warn("Throwing IllegalArgumentException from sort(array={})", array);
            throw new IllegalArgumentException("The input array cannot be null");
        }
        if (array.length == 0) {
            return array;
        }

        final int paddedSize = nextPowerOfTwo(array.length);
		log.debug("sort(array={}): paddedSize → {}", array, paddedSize);
        T[] paddedArray = Arrays.copyOf(array, paddedSize);

        // Fill the padded part with a maximum value
        final T maxValue = max(array);
		log.debug("sort(array={}): maxValue → {}", array, maxValue);
        Arrays.fill(paddedArray, array.length, paddedSize, maxValue);

        bitonicSort(paddedArray, 0, paddedSize, Direction.ASCENDING);
		log.debug("<<< Exiting sort(array={})", array);
        return Arrays.copyOf(paddedArray, array.length);
    }

    private <T extends Comparable<T>> void bitonicSort(final T[] array, final int low, final int cnt, final Direction direction) {
		log.debug(">>> Entering bitonicSort(array={},low={},cnt={},direction={})", array, low, cnt, direction);
        if (cnt > 1) {
            final int k = cnt / 2;

            // Sort first half in ascending order
            bitonicSort(array, low, k, Direction.ASCENDING);

            // Sort second half in descending order
            bitonicSort(array, low + k, cnt - k, Direction.DESCENDING);

            // Merge the whole sequence in ascending order
            bitonicMerge(array, low, cnt, direction);
        }
		log.debug("<<< Exiting bitonicSort(array={},low={},cnt={},direction={})", array, low, cnt, direction);
    }

    /**
     * Merges the bitonic sequence in the specified direction.
     *
     * @param <T> the type of elements in the array, which must be Comparable
     * @param array the array containing the bitonic sequence to be merged
     * @param low the starting index of the sequence to be merged
     * @param cnt the number of elements in the sequence to be merged
     * @param direction the direction of sorting
     */
    private <T extends Comparable<T>> void bitonicMerge(T[] array, int low, int cnt, Direction direction) {
		log.debug(">>> Entering bitonicMerge(array={},low={},cnt={},direction={})", array, low, cnt, direction);
        if (cnt > 1) {
            final int k = cnt / 2;

            final BiPredicate<T, T> areSorted = (direction == Direction.ASCENDING) ? (a, b) -> SortUtils.less(a, b) : (a, b) -> SortUtils.greater(a, b);
			log.debug("bitonicMerge(array={},low={},cnt={},direction={}): areSorted → {}", array, low, cnt, direction, areSorted);
            for (int i = low; i < low + k; i++) {
                if (!areSorted.test(array[i], array[i + k])) {
                    SortUtils.swap(array, i, i + k);
                }
            }

            bitonicMerge(array, low, k, direction);
            bitonicMerge(array, low + k, cnt - k, direction);
        }
		log.debug("<<< Exiting bitonicMerge(array={},low={},cnt={},direction={})", array, low, cnt, direction);
    }

    /**
     * Finds the next power of two greater than or equal to the given number.
     *
     * @param n the number
     * @return the next power of two
     */
    private static int nextPowerOfTwo(int n) {
		log.debug(">>> Entering nextPowerOfTwo(n={})", n);
        int count = 0;

		log.debug("nextPowerOfTwo(n={}): count → {}", n, count);
        // First n in the below condition is for the case where n is 0
        if ((n & (n - 1)) == 0) {
            return n;
        }

        while (n != 0) {
            n >>= 1;
            count += 1;
        }

		log.debug("<<< Exiting nextPowerOfTwo(n={})", n);
        return 1 << count;
    }

    /**
     * Finds the maximum element in the given array.
     *
     * @param <T> the type of elements in the array, which must implement the Comparable interface
     * @param array the array to be searched
     * @return the maximum element in the array
     * @throws IllegalArgumentException if the array is null or empty
     */
    private static <T extends Comparable<T>> T max(final T[] array) {
		log.debug(">>> Entering max(array={})", array);
		log.debug("<<< Exiting max(array={})", array);
        return Arrays.stream(array).max(Comparable::compareTo).orElseThrow();
    }
}
