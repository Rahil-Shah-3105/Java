package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The WaveSort algorithm sorts an array so that every alternate element is greater than its adjacent elements.
 * This implementation also provides a method to check if an array is wave sorted.
 */
public class WaveSort implements SortAlgorithm {
	private static final Logger log = LoggerFactory.getLogger(WaveSort.class);
    /**
     * Sorts the given array such that every alternate element is greater than its adjacent elements.
     *
     * @param array The array to be sorted.
     * @param <T> The type of elements in the array, which must be Comparable.
     * @return The sorted array.
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        for (int i = 0; i < array.length; i += 2) {
            if (i > 0 && SortUtils.less(array[i], array[i - 1])) {
                SortUtils.swap(array, i, i - 1);
            }
            if (i < array.length - 1 && SortUtils.less(array[i], array[i + 1])) {
                SortUtils.swap(array, i, i + 1);
            }
        }
		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    /**
     * Checks if the given array is wave sorted. An array is wave sorted if every alternate element is greater than its adjacent elements.
     *
     * @param array The array to check.
     * @param <T> The type of elements in the array, which must be Comparable.
     * @return true if the array is wave sorted, false otherwise.
     */
    public <T extends Comparable<T>> boolean isWaveSorted(T[] array) {
		log.debug(">>> Entering isWaveSorted(array={})", array);
        for (int i = 0; i < array.length; i += 2) {
            if (i > 0 && SortUtils.less(array[i], array[i - 1])) {
                return false;
            }
            if (i < array.length - 1 && SortUtils.less(array[i], array[i + 1])) {
                return false;
            }
        }
		log.debug("<<< Exiting isWaveSorted(array={})", array);
        return true;
    }
}
