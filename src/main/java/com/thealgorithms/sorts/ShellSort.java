package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ShellSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(ShellSort.class);

    /**
     * Implements generic shell sort.
     *
     * @param array the array to be sorted.
     * @param <T> the type of elements in the array.
     * @return the sorted array.
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        if (array.length == 0) {
            return array;
        }

        int gap = calculateInitialGap(array.length);
		log.debug("sort(array={}): gap → {}", array, gap);

        while (gap > 0) {
            performGapInsertionSort(array, gap);
            gap = calculateNextGap(gap);
        }

		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    /**
     * Calculates the initial gap value using the Knuth sequence.
     *
     * @param length the length of the array.
     * @return the initial gap value.
     */
    private int calculateInitialGap(final int length) {
		log.debug(">>> Entering calculateInitialGap(length={})", length);
        int gap = 1;
        while (gap < length / 3) {
            gap = 3 * gap + 1;
			log.debug("calculateInitialGap(length={}): gap → {}", length, gap);
        }
		log.debug("<<< Exiting calculateInitialGap(length={})", length);
        return gap;
    }

    /**
     * Calculates the next gap value.
     *
     * @param currentGap the current gap value.
     * @return the next gap value.
     */
    private int calculateNextGap(final int currentGap) {
		log.debug(">>> Entering calculateNextGap(currentGap={})", currentGap);
		log.debug("<<< Exiting calculateNextGap(currentGap={})", currentGap);
        return currentGap / 3;
    }

    /**
     * Performs an insertion sort for the specified gap value.
     *
     * @param array the array to be sorted.
     * @param gap the current gap value.
     * @param <T> the type of elements in the array.
     */
    private <T extends Comparable<T>> void performGapInsertionSort(final T[] array, final int gap) {
		log.debug(">>> Entering performGapInsertionSort(array={},gap={})", array, gap);
        for (int i = gap; i < array.length; i++) {
            T temp = array[i];
            int j;
            for (j = i; j >= gap && SortUtils.less(temp, array[j - gap]); j -= gap) {
                array[j] = array[j - gap];
            }
            array[j] = temp;
        }
		log.debug("<<< Exiting performGapInsertionSort(array={},gap={})", array, gap);
    }
}
