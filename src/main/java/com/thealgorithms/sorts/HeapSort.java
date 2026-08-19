package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Heap Sort algorithm implementation.
 *
 * Heap sort converts the array into a max-heap and repeatedly extracts the maximum
 * element to sort the array in increasing order.
 *
 * Time Complexity:
 * - Best case: O(n log n)
 * - Average case: O(n log n)
 * - Worst case: O(n log n)
 *
 * Space Complexity: O(1) – in-place sorting
 *
 * @see <a href="https://en.wikipedia.org/wiki/Heapsort">Heap Sort Algorithm</a>
 * @see SortAlgorithm
 */
public class HeapSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(HeapSort.class);

    /**
     * For simplicity, we are considering the heap root index as 1 instead of 0.
     * This approach simplifies future calculations. As a result, we decrease
     * the indexes by 1 when calling {@link SortUtils#less(Comparable, Comparable)}
     * and provide adjusted values to the {@link SortUtils#swap(Object[], int, int)} methods.
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        int n = array.length;
        heapify(array, n);
        while (n > 1) {
            SortUtils.swap(array, 0, n - 1);
            n--;
            siftDown(array, 1, n);
        }
		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    private <T extends Comparable<T>> void heapify(final T[] array, final int n) {
		log.debug(">>> Entering heapify(array={},n={})", array, n);
        for (int k = n / 2; k >= 1; k--) {
            siftDown(array, k, n);
        }
		log.debug("<<< Exiting heapify(array={},n={})", array, n);
    }

    private <T extends Comparable<T>> void siftDown(final T[] array, int k, final int n) {
		log.debug(">>> Entering siftDown(array={},k={},n={})", array, k, n);
        while (2 * k <= n) {
            int j = 2 * k;
            if (j < n && SortUtils.less(array[j - 1], array[j])) {
                j++;
            }
            if (!SortUtils.less(array[k - 1], array[j - 1])) {
                break;
            }
            SortUtils.swap(array, k - 1, j - 1);
            k = j;
        }
		log.debug("<<< Exiting siftDown(array={},k={},n={})", array, k, n);
    }
}
