package com.thealgorithms.sorts;

import static com.thealgorithms.sorts.SortUtils.less;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Generic merge sort algorithm.
 *
 * @see SortAlgorithm
 */
@SuppressWarnings("rawtypes")
class MergeSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(MergeSort.class);

    private Comparable[] tempArray;

    /**
     * Generic merge sort algorithm.
     *
     * Time Complexity:
     * - Best case: O(n log n)
     * - Average case: O(n log n)
     * - Worst case: O(n log n)
     *
     * Space Complexity: O(n) – requires auxiliary array for merging.
     *
     * @see SortAlgorithm
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] unsorted) {
		log.debug(">>> Entering sort(unsorted={})", unsorted);
        tempArray = new Comparable[unsorted.length];
        doSort(unsorted, 0, unsorted.length - 1);
		log.debug("sort(unsorted={}): tempArray → {}", unsorted, tempArray);
		log.debug("<<< Exiting sort(unsorted={})", unsorted);
        return unsorted;
    }

    /**
     * @param arr the array to be sorted.
     * @param left the first index of the array.
     * @param right the last index of the array.
     */
    private <T extends Comparable<T>> void doSort(T[] arr, int left, int right) {
		log.debug(">>> Entering doSort(arr={},left={},right={})", arr, left, right);
        if (left < right) {
            int mid = (left + right) >>> 1;
			log.debug("doSort(arr={},left={},right={}): mid → {}", arr, left, right, mid);
            doSort(arr, left, mid);
            doSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
		log.debug("<<< Exiting doSort(arr={},left={},right={})", arr, left, right);
    }

    /**
     * Merges two parts of an array.
     *
     * @param arr the array to be merged.
     * @param left the first index of the array.
     * @param mid the middle index of the array.
     * @param right the last index of the array merges two parts of an array in
     * increasing order.
     */
    @SuppressWarnings("unchecked")
    private <T extends Comparable<T>> void merge(T[] arr, int left, int mid, int right) {
		log.debug(">>> Entering merge(arr={},left={},mid={},right={})", arr, left, mid, right);
        int i = left;
        int j = mid + 1;
        System.arraycopy(arr, left, tempArray, left, right + 1 - left);

        for (int k = left; k <= right; k++) {
            if (j > right) {
                arr[k] = (T) tempArray[i++];
            } else if (i > mid) {
                arr[k] = (T) tempArray[j++];
            } else if (less(tempArray[j], tempArray[i])) {
                arr[k] = (T) tempArray[j++];
            } else {
                arr[k] = (T) tempArray[i++];
            }
        }
		log.debug("<<< Exiting merge(arr={},left={},mid={},right={})", arr, left, mid, right);
    }
}
