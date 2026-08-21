package com.thealgorithms.sorts;

import static com.thealgorithms.maths.Ceil.ceil;
import static com.thealgorithms.maths.Floor.floor;
import static com.thealgorithms.searches.QuickSelect.select;

import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A wiggle sort implementation based on John L.s' answer in
 * https://cs.stackexchange.com/questions/125372/how-to-wiggle-sort-an-array-in-linear-time-complexity
 * Also have a look at:
 * https://cs.stackexchange.com/questions/125372/how-to-wiggle-sort-an-array-in-linear-time-complexity?noredirect=1&lq=1
 * Not all arrays are wiggle-sortable. This algorithm detects non-wiggle-sortable inputs — for
 * example [1, 2, 2], or arrays where more than half the values are equal — and throws an
 * IllegalArgumentException instead of returning a wrongly ordered result.
 */
public class WiggleSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(WiggleSort.class);

    @Override
    public <T extends Comparable<T>> T[] sort(T[] unsorted) {
		log.debug(">>> Entering sort(unsorted={})", unsorted);
		log.debug("<<< Exiting sort(unsorted={})", unsorted);
        return wiggleSort(unsorted);
    }

    private int mapIndex(int index, int n) {
		log.debug(">>> Entering mapIndex(index={},n={})", index, n);
		log.debug("<<< Exiting mapIndex(index={},n={})", index, n);
        return ((2 * index + 1) % (n | 1));
    }

    /**
     * Modified Dutch National Flag Sort. See also: sorts/DutchNationalFlagSort
     *
     * @param sortThis array to sort into group "greater", "equal" and "smaller" than median
     * @param median   defines the groups
     * @param <T>      extends interface Comparable
     */
    private <T extends Comparable<T>> void triColorSort(T[] sortThis, T median) {
		log.debug(">>> Entering triColorSort(sortThis={},median={})", sortThis, median);
        int n = sortThis.length;
        int i = 0;
        int j = 0;
        int k = n - 1;
        while (j <= k) {
            if (0 < sortThis[mapIndex(j, n)].compareTo(median)) {
                SortUtils.swap(sortThis, mapIndex(j, n), mapIndex(i, n));
                i++;
                j++;
            } else if (0 > sortThis[mapIndex(j, n)].compareTo(median)) {
                SortUtils.swap(sortThis, mapIndex(j, n), mapIndex(k, n));
                k--;
            } else {
                j++;
            }
        }
		log.debug("<<< Exiting triColorSort(sortThis={},median={})", sortThis, median);
    }

    private <T extends Comparable<T>> T[] wiggleSort(T[] sortThis) {
		log.debug(">>> Entering wiggleSort(sortThis={})", sortThis);
        // find the median using quickSelect (if the result isn't in the array, use the next greater
        // value)
        T median;

        median = select(Arrays.asList(sortThis), (int) floor(sortThis.length / 2.0));

		log.debug("wiggleSort(sortThis={}): median → {}", sortThis, median);
        int numMedians = 0;

        for (T sortThi : sortThis) {
            if (0 == sortThi.compareTo(median)) {
                numMedians++;
            }
        }
        // added condition preventing off-by-one errors for odd arrays.
        // https://cs.stackexchange.com/questions/150886/how-to-find-wiggle-sortable-arrays-did-i-misunderstand-john-l-s-answer?noredirect=1&lq=1
        if (sortThis.length % 2 == 1 && numMedians == ceil(sortThis.length / 2.0)) {
            T smallestValue = select(Arrays.asList(sortThis), 0);
			log.debug("wiggleSort(sortThis={}): smallestValue → {}", sortThis, smallestValue);
            if (!(0 == smallestValue.compareTo(median))) {
				log.warn("Throwing IllegalArgumentException from wiggleSort(sortThis={})", sortThis);
                throw new IllegalArgumentException("For odd Arrays if the median appears ceil(n/2) times, "
                    + "the median has to be the smallest values in the array.");
            }
        }
        if (numMedians > ceil(sortThis.length / 2.0)) {
            throw new IllegalArgumentException("No more than half the number of values may be the same.");
        }

        triColorSort(sortThis, median);
		log.debug("<<< Exiting wiggleSort(sortThis={})", sortThis);
        return sortThis;
    }
}
