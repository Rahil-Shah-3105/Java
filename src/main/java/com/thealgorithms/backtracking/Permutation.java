package com.thealgorithms.backtracking;

import java.util.LinkedList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Finds all permutations of given array
 * @author Alan Piao (<a href="https://github.com/cpiao3">Git-Alan Piao</a>)
 */
public final class Permutation {
	private static final Logger log = LoggerFactory.getLogger(Permutation.class);
    private Permutation() {
	log.debug(">>> Entering Permutation()");
    }

    /**
     * Find all permutations of given array using backtracking
     * @param arr the array.
     * @param <T> the type of elements in the array.
     * @return a list of all permutations.
     */
    public static <T> List<T[]> permutation(T[] arr) {
		log.debug(">>> Entering permutation(arr={})", arr);
        T[] array = arr.clone();
        List<T[]> result = new LinkedList<>();
        backtracking(array, 0, result);
		log.debug("<<< Exiting permutation(arr={})", arr);
        return result;
    }

    /**
     * Backtrack all possible orders of a given array
     * @param arr the array.
     * @param index the starting index.
     * @param result the list contains all permutations.
     * @param <T> the type of elements in the array.
     */
    private static <T> void backtracking(T[] arr, int index, List<T[]> result) {
		log.debug(">>> Entering backtracking(arr={},index={},result={})", arr, index, result);
        if (index == arr.length) {
            result.add(arr.clone());
        }
        for (int i = index; i < arr.length; i++) {
            swap(index, i, arr);
            backtracking(arr, index + 1, result);
            swap(index, i, arr);
        }
		log.debug("<<< Exiting backtracking(arr={},index={},result={})", arr, index, result);
    }

    /**
     * Swap two element for a given array
     * @param a first index
     * @param b second index
     * @param arr the array.
     * @param <T> the type of elements in the array.
     */
    private static <T> void swap(int a, int b, T[] arr) {
		log.debug(">>> Entering swap(a={},b={},arr={})", a, b, arr);
        T temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
		log.debug("<<< Exiting swap(a={},b={},arr={})", a, b, arr);
    }
}
