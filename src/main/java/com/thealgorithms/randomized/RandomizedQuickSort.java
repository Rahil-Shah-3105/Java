package com.thealgorithms.randomized;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class implements the Randomized QuickSort algorithm.
 * It selects a pivot randomly to improve performance on sorted or nearly sorted data.
 * @author Vibhu Khera
 */
public final class RandomizedQuickSort {
private static final Logger log = LoggerFactory.getLogger(RandomizedQuickSort.class);

    private RandomizedQuickSort() {
		log.debug(">>> Entering RandomizedQuickSort()");
		log.debug("<<< Exiting RandomizedQuickSort()");
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Sorts the array using the randomized quicksort algorithm.
     *
     * @param arr the array to sort
     * @param low the starting index of the array
     * @param high the ending index of the array
     */
    public static void randomizedQuickSort(int[] arr, int low, int high) {
		log.debug(">>> Entering randomizedQuickSort(arr={},low={},high={})", arr, low, high);
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
			log.debug("randomizedQuickSort(arr={},low={},high={}): pivotIndex → {}", arr, low, high, pivotIndex);
            randomizedQuickSort(arr, low, pivotIndex - 1);
            randomizedQuickSort(arr, pivotIndex + 1, high);
        }
		log.debug("<<< Exiting randomizedQuickSort(arr={},low={},high={})", arr, low, high);
    }

    /**
     * Partitions the array around a pivot chosen randomly.
     *
     * @param arr the array to partition
     * @param low the starting index
     * @param high the ending index
     * @return the index of the pivot after partitioning
     */
    private static int partition(int[] arr, int low, int high) {
		log.debug(">>> Entering partition(arr={},low={},high={})", arr, low, high);
        int pivotIndex = low + (int) (Math.random() * (high - low + 1));
        int pivotValue = arr[pivotIndex];
		log.debug("partition(arr={},low={},high={}): pivotIndex → {}", arr, low, high, pivotIndex);
        swap(arr, pivotIndex, high); // Move pivot to end
        int storeIndex = low;
        for (int i = low; i < high; i++) {
            if (arr[i] < pivotValue) {
                swap(arr, storeIndex, i);
                storeIndex++;
            }
        }
        swap(arr, storeIndex, high); // Move pivot to its final place
		log.debug("<<< Exiting partition(arr={},low={},high={})", arr, low, high);
        return storeIndex;
    }

    /**
     * Swaps two elements in the array, only if the indices are different.
     *
     * @param arr the array in which elements are to be swapped
     * @param i the first index
     * @param j the second index
     */
    private static void swap(int[] arr, int i, int j) {
		log.debug(">>> Entering swap(arr={},i={},j={})", arr, i, j);
        // Skip if indices are the same
        if (i == j) {
            return;
        }
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
		log.debug("<<< Exiting swap(arr={},i={},j={})", arr, i, j);
    }
}
