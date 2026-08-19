package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Amir Hassan (https://github.com/ahsNT)
 * @see SortAlgorithm
 */
public class SlowSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(SlowSort.class);

    @Override
    public <T extends Comparable<T>> T[] sort(T[] unsortedArray) {
		log.debug(">>> Entering sort(unsortedArray={})", unsortedArray);
        sort(unsortedArray, 0, unsortedArray.length - 1);
        return unsortedArray;
    }

    private <T extends Comparable<T>> void sort(T[] array, int i, int j) {
        if (SortUtils.greaterOrEqual(i, j)) {
            return;
        }
        final int m = (i + j) >>> 1;
        sort(array, i, m);
        sort(array, m + 1, j);
        if (SortUtils.less(array[j], array[m])) {
            SortUtils.swap(array, j, m);
        }
        sort(array, i, j - 1);
    }
}
