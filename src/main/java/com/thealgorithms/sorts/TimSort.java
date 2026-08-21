package com.thealgorithms.sorts;

import static com.thealgorithms.sorts.SortUtils.less;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This is simplified TimSort algorithm implementation. The original one is more complicated.
 * <p>
 * For more details @see <a href="https://en.wikipedia.org/wiki/Timsort">TimSort Algorithm</a>
 */
@SuppressWarnings({"rawtypes", "unchecked"})
class TimSort implements SortAlgorithm {
	private static final Logger log = LoggerFactory.getLogger(TimSort.class);
    private static final int SUB_ARRAY_SIZE = 32;
    private Comparable[] aux;

    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        final int n = array.length;

        InsertionSort insertionSort = new InsertionSort();
		log.debug("sort(array={}): insertionSort → {}", array, insertionSort);
        for (int i = 0; i < n; i += SUB_ARRAY_SIZE) {
            insertionSort.sort(array, i, Math.min(i + SUB_ARRAY_SIZE, n));
        }

        aux = new Comparable[n];
		log.debug("sort(array={}): aux → {}", array, aux);
        for (int sz = SUB_ARRAY_SIZE; sz < n; sz = sz + sz) {
            for (int lo = 0; lo < n - sz; lo += sz + sz) {
                merge(array, lo, lo + sz - 1, Math.min(lo + sz + sz - 1, n - 1));
            }
        }

		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    private <T extends Comparable<T>> void merge(T[] a, final int lo, final int mid, final int hi) {
		log.debug(">>> Entering merge(a={},lo={},mid={},hi={})", a, lo, mid, hi);
        int i = lo;
        int j = mid + 1;
        System.arraycopy(a, lo, aux, lo, hi + 1 - lo);

        for (int k = lo; k <= hi; k++) {
            if (j > hi) {
                a[k] = (T) aux[i++];
            } else if (i > mid) {
                a[k] = (T) aux[j++];
            } else if (less(aux[j], aux[i])) {
                a[k] = (T) aux[j++];
            } else {
                a[k] = (T) aux[i++];
            }
        }
		log.debug("<<< Exiting merge(a={},lo={},mid={},hi={})", a, lo, mid, hi);
    }
}
