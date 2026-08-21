package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AdaptiveMergeSort implements SortAlgorithm {
	private static final Logger log = LoggerFactory.getLogger(AdaptiveMergeSort.class);
    @SuppressWarnings("unchecked")
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        if (array.length <= 1) {
            return array;
        }
        T[] aux = array.clone();
        sort(array, aux, 0, array.length - 1);
		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    private <T extends Comparable<T>> void sort(T[] array, T[] aux, int low, int high) {
        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        sort(array, aux, low, mid);
        sort(array, aux, mid + 1, high);
        merge(array, aux, low, mid, high);
    }

    private <T extends Comparable<T>> void merge(T[] array, T[] aux, int low, int mid, int high) {
		log.debug(">>> Entering merge(array={},aux={},low={},mid={},high={})", array, aux, low, mid, high);
        System.arraycopy(array, low, aux, low, high - low + 1);
        int i = low;
        int j = mid + 1;
        for (int k = low; k <= high; k++) {
            if (i > mid) {
                array[k] = aux[j++];
            } else if (j > high) {
                array[k] = aux[i++];
            } else if (SortUtils.less(aux[j], aux[i])) {
                array[k] = aux[j++];
            } else {
                array[k] = aux[i++];
            }
        }
		log.debug("<<< Exiting merge(array={},aux={},low={},mid={},high={})", array, aux, low, mid, high);
    }
}
