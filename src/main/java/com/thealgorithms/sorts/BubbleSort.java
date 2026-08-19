package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Varun Upadhyay (https://github.com/varunu28)
 * @author Podshivalov Nikita (https://github.com/nikitap492)
 * @see SortAlgorithm
 */
class BubbleSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(BubbleSort.class);

    /**
     * Implements generic bubble sort algorithm.
     *
     * Time Complexity:
     * - Best case: O(n) – array is already sorted.
     * - Average case: O(n^2)
     * - Worst case: O(n^2)
     *
     * Space Complexity: O(1) – in-place sorting.
     *
     * @param array the array to be sorted.
     * @param <T> the type of elements in the array.
     * @return the sorted array.
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        for (int i = 1, size = array.length; i < size; ++i) {
            boolean swapped = false;
			log.debug("sort(array={}): swapped → {}", array, swapped);
            for (int j = 0; j < size - i; ++j) {
                if (SortUtils.greater(array[j], array[j + 1])) {
                    SortUtils.swap(array, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }
}
