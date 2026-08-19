package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.SearchAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * An iterative implementation of the Ternary Search algorithm.
 *
 * <p>
 * Ternary search is a divide-and-conquer algorithm that splits the array into three parts
 * instead of two, as in binary search. This implementation is iterative, reducing the overhead
 * associated with recursive function calls. However, the recursive version can also be optimized
 * by the Java compiler to resemble the iterative version, resulting in similar performance.
 *
 * <p>
 * Worst-case performance: Θ(log3(N))<br>
 * Best-case performance: O(1)<br>
 * Average performance: Θ(log3(N))<br>
 * Worst-case space complexity: O(1)
 *
 * <p>
 * This class implements the {@link SearchAlgorithm} interface, providing a generic search method
 * for any comparable type.
 *
 * @see SearchAlgorithm
 * @see TernarySearch
 * @since 2018-04-13
 */
public class IterativeTernarySearch implements SearchAlgorithm {
private static final Logger log = LoggerFactory.getLogger(IterativeTernarySearch.class);

    @Override
    public <T extends Comparable<T>> int find(T[] array, T key) {
		log.debug(">>> Entering find(array={},key={})", array, key);
        if (array == null || array.length == 0 || key == null) {
            return -1;
        }
        if (array.length == 1) {
            return array[0].compareTo(key) == 0 ? 0 : -1;
        }

        int left = 0;
		log.debug("find(array={},key={}): left → {}", array, key, left);
        int right = array.length - 1;
		log.debug("find(array={},key={}): right → {}", array, key, right);

        while (right > left) {
            int leftCmp = array[left].compareTo(key);
			log.debug("find(array={},key={}): leftCmp → {}", array, key, leftCmp);
            int rightCmp = array[right].compareTo(key);
			log.debug("find(array={},key={}): rightCmp → {}", array, key, rightCmp);
            if (leftCmp == 0) {
                return left;
            }
            if (rightCmp == 0) {
                return right;
            }

            int leftThird = left + (right - left) / 3 + 1;
			log.debug("find(array={},key={}): leftThird → {}", array, key, leftThird);
            int rightThird = right - (right - left) / 3 - 1;
			log.debug("find(array={},key={}): rightThird → {}", array, key, rightThird);

            if (array[leftThird].compareTo(key) <= 0) {
                left = leftThird;
            } else {
                right = rightThird;
            }
        }

		log.debug("<<< Exiting find(array={},key={})", array, key);
        return -1;
    }
}
