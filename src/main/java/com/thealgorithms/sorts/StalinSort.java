package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StalinSort implements SortAlgorithm {
	private static final Logger log = LoggerFactory.getLogger(StalinSort.class);
    @SuppressWarnings("unchecked")
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        if (array.length == 0) {
            return array;
        }
        int currentIndex = 0;
        for (int i = 1; i < array.length; i++) {
            if (SortUtils.greaterOrEqual(array[i], array[currentIndex])) {
                currentIndex++;
                array[currentIndex] = array[i];
            }
        }
        // Create a result array with sorted elements
        T[] result = (T[]) java.lang.reflect.Array.newInstance(array.getClass().getComponentType(), currentIndex + 1);
        System.arraycopy(array, 0, result, 0, currentIndex + 1);
		log.debug("<<< Exiting sort(array={})", array);
        return result;
    }
}
