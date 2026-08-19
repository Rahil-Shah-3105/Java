package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * BinaryInsertionSort class implements the SortAlgorithm interface using the binary insertion sort technique.
 * Binary Insertion Sort improves upon the simple insertion sort by using binary search to find the appropriate
 * location to insert the new element, reducing the number of comparisons in the insertion step.
 */
public class BinaryInsertionSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(BinaryInsertionSort.class);

    /**
     * Sorts the given array using the Binary Insertion Sort algorithm.
     *
     * @param <T> the type of elements in the array, which must implement the Comparable interface
     * @param array the array to be sorted
     * @return the sorted array
     */
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        for (int i = 1; i < array.length; i++) {
            final T temp = array[i];
            int low = 0;
			log.debug("sort(array={}): low → {}", array, low);
            int high = i - 1;
			log.debug("sort(array={}): high → {}", array, high);

            while (low <= high) {
                final int mid = (low + high) >>> 1;
				log.debug("sort(array={}): mid → {}", array, mid);
                if (SortUtils.less(temp, array[mid])) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            for (int j = i; j >= low + 1; j--) {
                array[j] = array[j - 1];
            }

            array[low] = temp;
        }
		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }
}
