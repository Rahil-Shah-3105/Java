package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * BubbleSort algorithm implemented using recursion
 */
public class BubbleSortRecursive implements SortAlgorithm {
	private static final Logger log = LoggerFactory.getLogger(BubbleSortRecursive.class);
    /**
     * @param array - an array should be sorted
     * @return sorted array
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        bubbleSort(array, array.length);
		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    /**
     * BubbleSort algorithm implements using recursion
     *
     * @param array array contains elements
     * @param len length of given array
     */
    private static <T extends Comparable<T>> void bubbleSort(T[] array, int len) {
		log.debug(">>> Entering bubbleSort(array={},len={})", array, len);
        boolean swapped = false;
        for (int i = 0; i < len - 1; ++i) {
			log.debug("bubbleSort(array={},len={}): swapped → {}", array, len, swapped);
            if (SortUtils.greater(array[i], array[i + 1])) {
                SortUtils.swap(array, i, i + 1);
                swapped = true;
            }
        }
        if (swapped) {
            bubbleSort(array, len - 1);
        }
		log.debug("<<< Exiting bubbleSort(array={},len={})", array, len);
    }
}
