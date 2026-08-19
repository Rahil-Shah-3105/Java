package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.SearchAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Searches for a key in a sorted array that has been rotated at an unknown pivot.
 *
 * <p>
 * Example:
private static final Logger log = LoggerFactory.getLogger(RotatedBinarySearch.class);
 * {@code [8, 9, 10, 1, 2, 3, 4, 5, 6, 7]}
 *
 * <p>
 * This is a modified binary search. When the array contains no duplicates, the
 * time complexity is {@code O(log n)}. With duplicates, the algorithm still
 * works but may degrade to {@code O(n)} in the worst case.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Search_in_rotated_sorted_array">Search in rotated sorted array</a>
 * @see SearchAlgorithm
 */
public final class RotatedBinarySearch implements SearchAlgorithm {

    @Override
    public <T extends Comparable<T>> int find(T[] array, T key) {
		log.debug(">>> Entering find(array={},key={})", array, key);
        int left = 0;
        int right = array.length - 1;
		log.debug("find(array={},key={}): right → {}", array, key, right);
		log.debug("find(array={},key={}): left → {}", array, key, left);

        while (left <= right) {
            int middle = (left + right) >>> 1;
			log.debug("find(array={},key={}): middle → {}", array, key, middle);
            int cmp = key.compareTo(array[middle]);
			log.debug("find(array={},key={}): cmp → {}", array, key, cmp);
            if (cmp == 0) {
                return middle;
            }

            // Handle duplicates: if we cannot determine which side is sorted.
            if (array[left].compareTo(array[middle]) == 0 && array[middle].compareTo(array[right]) == 0) {
                left++;
                right--;
                continue;
            }

            // Left half is sorted.
            if (array[left].compareTo(array[middle]) <= 0) {
                if (array[left].compareTo(key) <= 0 && key.compareTo(array[middle]) < 0) {
                    right = middle - 1;
                } else {
                    left = middle + 1;
                }
            } else {
                // Right half is sorted.
                if (array[middle].compareTo(key) < 0 && key.compareTo(array[right]) <= 0) {
                    left = middle + 1;
                } else {
                    right = middle - 1;
                }
            }
        }

		log.debug("<<< Exiting find(array={},key={})", array, key);
        return -1;
    }
}
