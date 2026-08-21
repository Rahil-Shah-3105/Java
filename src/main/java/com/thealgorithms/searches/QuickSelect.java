package com.thealgorithms.searches;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * An implementation of the Quickselect algorithm as described
 * <a href="https://en.wikipedia.org/wiki/Median_of_medians">here</a>.
 */
public final class QuickSelect {
	private static final Logger log = LoggerFactory.getLogger(QuickSelect.class);
    private QuickSelect() {
	log.debug(">>> Entering QuickSelect()");
    }

    /**
     * Selects the {@code n}-th largest element of {@code list}, i.e. the element that would
     * be at index n if the list was sorted.
     * <p>
     * Calling this function might change the order of elements in {@code list}.
     *
     * @param list the list of elements
     * @param n    the index
     * @param <T>  the type of list elements
     * @return the n-th largest element in the list
     * @throws IndexOutOfBoundsException if n is less than 0 or greater or equal to
     *                                   the number of elements in the list
     * @throws IllegalArgumentException  if the list is empty
     * @throws NullPointerException      if {@code list} is null
     */
    public static <T extends Comparable<T>> T select(List<T> list, int n) {
		log.debug(">>> Entering select(list={},n={})", list, n);
        Objects.requireNonNull(list, "The list of elements must not be null.");

        if (list.isEmpty()) {
            String msg = "The list of elements must not be empty.";
			log.warn("Throwing IllegalArgumentException from select(list={},n={})", list, n);
			log.debug("select(list={},n={}): msg → {}", list, n, msg);
            throw new IllegalArgumentException(msg);
        }

        if (n < 0) {
            String msg = "The index must not be negative.";
			log.warn("Throwing IndexOutOfBoundsException from select(list={},n={})", list, n);
            throw new IndexOutOfBoundsException(msg);
        }

        if (n >= list.size()) {
            String msg = "The index must be less than the number of elements.";
            throw new IndexOutOfBoundsException(msg);
        }

        int index = selectIndex(list, n);
		log.debug("<<< Exiting select(list={},n={})", list, n);
        return list.get(index);
    }

    private static <T extends Comparable<T>> int selectIndex(List<T> list, int n) {
		log.debug(">>> Entering selectIndex(list={},n={})", list, n);
        return selectIndex(list, 0, list.size() - 1, n);
    }

    private static <T extends Comparable<T>> int selectIndex(List<T> list, int left, int right, int n) {
        while (true) {
            if (left == right) {
                return left;
            }
            int pivotIndex = pivot(list, left, right);
            pivotIndex = partition(list, left, right, pivotIndex, n);
            if (n == pivotIndex) {
                return n;
            } else if (n < pivotIndex) {
                right = pivotIndex - 1;
            } else {
                left = pivotIndex + 1;
            }
        }
    }

    private static <T extends Comparable<T>> int partition(List<T> list, int left, int right, int pivotIndex, int n) {
		log.debug(">>> Entering partition(list={},left={},right={},pivotIndex={},n={})", list, left, right, pivotIndex, n);
        T pivotValue = list.get(pivotIndex);
        Collections.swap(list, pivotIndex, right);
		log.debug("partition(list={},left={},right={},pivotIndex={},n={}): pivotValue → {}", list, left, right, pivotIndex, n, pivotValue);
        int storeIndex = left;

        for (int i = left; i < right; i++) {
            if (list.get(i).compareTo(pivotValue) < 0) {
                Collections.swap(list, storeIndex, i);
                storeIndex++;
            }
        }

        int storeIndexEq = storeIndex;

        for (int i = storeIndex; i < right; i++) {
            if (list.get(i).compareTo(pivotValue) == 0) {
                Collections.swap(list, storeIndexEq, i);
                storeIndexEq++;
            }
        }

        Collections.swap(list, right, storeIndexEq);

		log.debug("<<< Exiting partition(list={},left={},right={},pivotIndex={},n={})", list, left, right, pivotIndex, n);
        return (n < storeIndex) ? storeIndex : Math.min(n, storeIndexEq);
    }

    private static <T extends Comparable<T>> int pivot(List<T> list, int left, int right) {
		log.debug(">>> Entering pivot(list={},left={},right={})", list, left, right);
        if (right - left < 5) {
            return partition5(list, left, right);
        }

        for (int i = left; i < right; i += 5) {
            int subRight = i + 4;
			log.debug("pivot(list={},left={},right={}): subRight → {}", list, left, right, subRight);
            if (subRight > right) {
                subRight = right;
            }
            int median5 = partition5(list, i, subRight);
			log.debug("pivot(list={},left={},right={}): median5 → {}", list, left, right, median5);
            int rightIndex = left + (i - left) / 5;
			log.debug("pivot(list={},left={},right={}): rightIndex → {}", list, left, right, rightIndex);
            Collections.swap(list, median5, rightIndex);
        }

        int mid = (right - left) / 10 + left + 1;
		log.debug("pivot(list={},left={},right={}): mid → {}", list, left, right, mid);
        int rightIndex = left + (right - left) / 5;
		log.debug("<<< Exiting pivot(list={},left={},right={})", list, left, right);
        return selectIndex(list, left, rightIndex, mid);
    }

    private static <T extends Comparable<T>> int partition5(List<T> list, int left, int right) {
		log.debug(">>> Entering partition5(list={},left={},right={})", list, left, right);
        List<T> ts = list.subList(left, right);
        ts.sort(Comparator.naturalOrder());
		log.debug("partition5(list={},left={},right={}): ts → {}", list, left, right, ts);
		log.debug("<<< Exiting partition5(list={},left={},right={})", list, left, right);
        return (left + right) >>> 1;
    }
}
