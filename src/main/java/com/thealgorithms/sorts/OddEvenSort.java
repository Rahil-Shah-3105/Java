package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * OddEvenSort class implements the SortAlgorithm interface using the odd-even sort technique.
 * Odd-even sort is a comparison sort related to bubble sort.
 * It operates by comparing all (odd, even)-indexed pairs of adjacent elements in the list and, if a pair is in the wrong order, swapping them.
 * The next step repeats this process for (even, odd)-indexed pairs. This process continues until the list is sorted.
 *
 */
public final class OddEvenSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(OddEvenSort.class);

    /**
     * Sorts the given array using the Odd-Even Sort algorithm.
     *
     * @param <T> the type of elements in the array, which must implement the Comparable interface
     * @param array the array to be sorted
     * @return the sorted array
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        boolean sorted = false;
        while (!sorted) {
            sorted = performOddSort(array);
            sorted = performEvenSort(array) && sorted;
			log.debug("sort(array={}): sorted → {}", array, sorted);
        }

		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    private <T extends Comparable<T>> boolean performOddSort(T[] array) {
		log.debug(">>> Entering performOddSort(array={})", array);
        boolean sorted = true;
        for (int i = 1; i < array.length - 1; i += 2) {
			log.debug("performOddSort(array={}): sorted → {}", array, sorted);
            if (SortUtils.greater(array[i], array[i + 1])) {
                SortUtils.swap(array, i, i + 1);
                sorted = false;
            }
        }
		log.debug("<<< Exiting performOddSort(array={})", array);
        return sorted;
    }

    private <T extends Comparable<T>> boolean performEvenSort(T[] array) {
		log.debug(">>> Entering performEvenSort(array={})", array);
        boolean sorted = true;
        for (int i = 0; i < array.length - 1; i += 2) {
			log.debug("performEvenSort(array={}): sorted → {}", array, sorted);
            if (SortUtils.greater(array[i], array[i + 1])) {
                SortUtils.swap(array, i, i + 1);
                sorted = false;
            }
        }
		log.debug("<<< Exiting performEvenSort(array={})", array);
        return sorted;
    }
}
