package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class that implements the Selection Sort algorithm using recursion.
 */
public class SelectionSortRecursive implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(SelectionSortRecursive.class);

    /**
     * Sorts an array using recursive selection sort.
     *
     * @param array the array to be sorted
     * @param <T>   the type of elements in the array (must be Comparable)
     * @return the sorted array
     */
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        if (array.length == 0) {
            return array;
        }
        recursiveSelectionSort(array, 0);
		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    /**
     * Recursively sorts the array using selection sort.
     *
     * @param array the array to be sorted
     * @param index the current index to start sorting from
     * @param <T>   the type of elements in the array (must be Comparable)
     */
    private static <T extends Comparable<T>> void recursiveSelectionSort(T[] array, final int index) {
		log.debug(">>> Entering recursiveSelectionSort(array={},index={})", array, index);
        if (index == array.length - 1) {
            return;
        }

        SortUtils.swap(array, index, findMinIndex(array, index));

        // Recursively call selection sort for the remaining array
        recursiveSelectionSort(array, index + 1);
		log.debug("<<< Exiting recursiveSelectionSort(array={},index={})", array, index);
    }

    /**
     * Finds the index of the minimum element in the array starting from the given index.
     *
     * @param array the array to search
     * @param start the starting index for the search
     * @param <T>   the type of elements in the array
     * @return the index of the minimum element
     */
    private static <T extends Comparable<T>> int findMinIndex(T[] array, final int start) {
		log.debug(">>> Entering findMinIndex(array={},start={})", array, start);
        // Base case: if start is the last index, return start
        if (start == array.length - 1) {
            return start;
        }

        // Recursive call to find the minimum index in the rest of the array
        final int minIndexInRest = findMinIndex(array, start + 1);
		log.debug("findMinIndex(array={},start={}): minIndexInRest → {}", array, start, minIndexInRest);

        // Return the index of the smaller element between array[start] and the minimum element in the rest of the array
		log.debug("<<< Exiting findMinIndex(array={},start={})", array, start);
        return SortUtils.less(array[start], array[minIndexInRest]) ? start : minIndexInRest;
    }
}
