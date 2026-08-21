package com.thealgorithms.sorts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * StrandSort class implementing the SortAlgorithm interface using arrays.
 */
public final class StrandSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(StrandSort.class);

    /**
     * Sorts the given array using the Strand Sort algorithm.
     *
     * @param <T> The type of elements to be sorted, must be Comparable.
     * @param array The array to be sorted.
     * @return The sorted array.
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        List<T> unsortedList = new ArrayList<>(Arrays.asList(array));
		log.debug("sort(array={}): unsortedList → {}", array, unsortedList);
        List<T> sortedList = strandSort(unsortedList);
		log.debug("sort(array={}): sortedList → {}", array, sortedList);
		log.debug("<<< Exiting sort(array={})", array);
        return sortedList.toArray(array);
    }

    /**
     * Strand Sort algorithm that sorts a list.
     *
     * @param <T> The type of elements to be sorted, must be Comparable.
     * @param list The list to be sorted.
     * @return The sorted list.
     */
    private static <T extends Comparable<? super T>> List<T> strandSort(List<T> list) {
		log.debug(">>> Entering strandSort(list={})", list);
        if (list.size() <= 1) {
            return list;
        }

        List<T> result = new ArrayList<>();
		log.debug("strandSort(list={}): result → {}", list, result);
        while (!list.isEmpty()) {
            final List<T> sorted = new ArrayList<>();
			log.debug("strandSort(list={}): sorted → {}", list, sorted);
            sorted.add(list.removeFirst());
            for (int i = 0; i < list.size();) {
                if (sorted.getLast().compareTo(list.get(i)) <= 0) {
                    sorted.add(list.remove(i));
                } else {
                    i++;
                }
            }
            result = merge(result, sorted);
        }
		log.debug("<<< Exiting strandSort(list={})", list);
        return result;
    }

    /**
     * Merges two sorted lists into one sorted list.
     *
     * @param <T> The type of elements to be sorted, must be Comparable.
     * @param left The first sorted list.
     * @param right The second sorted list.
     * @return The merged sorted list.
     */
    private static <T extends Comparable<? super T>> List<T> merge(List<T> left, List<T> right) {
		log.debug(">>> Entering merge(left={},right={})", left, right);
        List<T> result = new ArrayList<>();
        int i = 0;
		log.debug("merge(left={},right={}): result → {}", left, right, result);
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }
        result.addAll(left.subList(i, left.size()));
        result.addAll(right.subList(j, right.size()));
		log.debug("<<< Exiting merge(left={},right={})", left, right);
        return result;
    }
}
