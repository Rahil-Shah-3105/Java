package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.SearchAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The LowerBound method is used to return an index pointing to the first
 * element in the range [first, last) which has a value not less than val, i.e.
 * the index of the next smallest number just greater than or equal to that
 * number. If there are multiple values that are equal to val it returns the
 * index of the first such value.
 *
 * <p>
 * This is an extension of BinarySearch.
 *
 * <p>
 * Worst-case performance O(log n) Best-case performance O(1) Average
 * performance O(log n) Worst-case space complexity O(1)
 *
 * @author Pratik Padalia (https://github.com/15pratik)
 * @see SearchAlgorithm
 * @see BinarySearch
 */
class LowerBound implements SearchAlgorithm {
private static final Logger log = LoggerFactory.getLogger(LowerBound.class);

    /**
     * @param array is an array where the LowerBound value is to be found
     * @param key is an element for which the LowerBound is to be found
     * @param <T> is any comparable type
     * @return index of the LowerBound element
     */
    @Override
    public <T extends Comparable<T>> int find(T[] array, T key) {
		log.debug(">>> Entering find(array={},key={})", array, key);
		log.debug("<<< Exiting find(array={},key={})", array, key);
        return search(array, key, 0, array.length - 1);
    }

    /**
     * This method implements the Generic Binary Search
     *
     * @param array The array to make the binary search
     * @param key The number you are looking for
     * @param left The lower bound
     * @param right The upper bound
     * @return the location of the key
     */
    private <T extends Comparable<T>> int search(T[] array, T key, int left, int right) {
		log.debug(">>> Entering search(array={},key={},left={},right={})", array, key, left, right);
        if (right <= left) {
            return left;
        }

        // find median
        int median = (left + right) >>> 1;
		log.debug("search(array={},key={},left={},right={}): median → {}", array, key, left, right, median);
        int comp = key.compareTo(array[median]);
		log.debug("search(array={},key={},left={},right={}): comp → {}", array, key, left, right, comp);

        if (comp == 0) {
            return median;
        } else if (comp < 0) {
            // median position can be a possible solution
            return search(array, key, left, median);
        } else {
            // key we are looking is greater, so we must look on the right of median position
			log.debug("<<< Exiting search(array={},key={},left={},right={})", array, key, left, right);
            return search(array, key, median + 1, right);
        }
    }
}
