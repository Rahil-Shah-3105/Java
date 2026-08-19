package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of pancake sort
 *
 * @author Podshivalov Nikita (https://github.com/nikitap492)
 * @since 2018-04-10
 */
public class PancakeSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(PancakeSort.class);

    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        if (array.length < 2) {
            return array;
        }

        for (int currentSize = 0; currentSize < array.length; currentSize++) {
            int maxIndex = findIndexOfMax(array, currentSize);
			log.debug("sort(array={}): maxIndex → {}", array, maxIndex);
            SortUtils.flip(array, maxIndex, array.length - 1 - currentSize);
        }

		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    /**
     * Finds the index of the maximum element in the array up to the given size.
     *
     * @param array      the array to be searched
     * @param currentSize the current size of the unsorted portion of the array
     * @param <T>        the type of elements in the array
     * @return the index of the maximum element
     */
    private <T extends Comparable<T>> int findIndexOfMax(T[] array, int currentSize) {
		log.debug(">>> Entering findIndexOfMax(array={},currentSize={})", array, currentSize);
        T max = array[0];
        int maxIndex = 0;
		log.debug("findIndexOfMax(array={},currentSize={}): maxIndex → {}", array, currentSize, maxIndex);
		log.debug("findIndexOfMax(array={},currentSize={}): max → {}", array, currentSize, max);
        for (int i = 0; i < array.length - currentSize; i++) {
            if (SortUtils.less(max, array[i])) {
                max = array[i];
                maxIndex = i;
            }
        }
		log.debug("<<< Exiting findIndexOfMax(array={},currentSize={})", array, currentSize);
        return maxIndex;
    }
}
