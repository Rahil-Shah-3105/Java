package com.thealgorithms.sorts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PigeonholeSort {
	private static final Logger log = LoggerFactory.getLogger(PigeonholeSort.class);
    private PigeonholeSort() {
	log.debug(">>> Entering PigeonholeSort()");
    }

    /**
     * Sorts the given array using the pigeonhole sort algorithm.
     *
     * @param array the array to be sorted
     * @throws IllegalArgumentException if any negative integers are found
     * @return the sorted array
     */
    public static int[] sort(int[] array) {
	log.debug(">>> Entering sort(array={})", array);

        checkForNegativeInput(array);

        if (array.length == 0) {
            return array;
        }

        final int maxElement = Arrays.stream(array).max().orElseThrow();
		log.debug("sort(array={}): maxElement → {}", array, maxElement);
        final List<List<Integer>> pigeonHoles = createPigeonHoles(maxElement);

        populatePigeonHoles(array, pigeonHoles);
        collectFromPigeonHoles(array, pigeonHoles);

		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    /**
     * Checks if the array contains any negative integers.
     *
     * @param array the array to be checked
     * @throws IllegalArgumentException if any negative integers are found
     */
    private static void checkForNegativeInput(int[] array) {
		log.debug(">>> Entering checkForNegativeInput(array={})", array);
        for (final int number : array) {
            if (number < 0) {
				log.warn("Throwing IllegalArgumentException from checkForNegativeInput(array={})", array);
                throw new IllegalArgumentException("Array contains negative integers.");
            }
        }
		log.debug("<<< Exiting checkForNegativeInput(array={})", array);
    }

    /**
     * Creates pigeonholes for sorting using an ArrayList of ArrayLists.
     *
     * @param maxElement the maximum element in the array
     * @return an ArrayList of ArrayLists
     */
    private static List<List<Integer>> createPigeonHoles(int maxElement) {
		log.debug(">>> Entering createPigeonHoles(maxElement={})", maxElement);
        List<List<Integer>> pigeonHoles = new ArrayList<>(maxElement + 1);
        for (int i = 0; i <= maxElement; i++) {
            pigeonHoles.add(new ArrayList<>());
        }
		log.debug("<<< Exiting createPigeonHoles(maxElement={})", maxElement);
        return pigeonHoles;
    }

    /**
     * Populates the pigeonholes with elements from the array.
     *
     * @param array the array to be sorted
     * @param pigeonHoles the pigeonholes to be populated
     */
    private static void populatePigeonHoles(int[] array, List<List<Integer>> pigeonHoles) {
		log.debug(">>> Entering populatePigeonHoles(array={},pigeonHoles={})", array, pigeonHoles);
        for (int element : array) {
            pigeonHoles.get(element).add(element);
        }
		log.debug("<<< Exiting populatePigeonHoles(array={},pigeonHoles={})", array, pigeonHoles);
    }

    /**
     * Collects sorted elements from the pigeonholes back into the array.
     *
     * @param array the array to be sorted
     * @param pigeonHoles the populated pigeonholes
     */
    private static void collectFromPigeonHoles(int[] array, Iterable<List<Integer>> pigeonHoles) {
		log.debug(">>> Entering collectFromPigeonHoles(array={},pigeonHoles={})", array, pigeonHoles);
        int index = 0;
        for (final var pigeonHole : pigeonHoles) {
            for (final int element : pigeonHole) {
                array[index++] = element;
            }
        }
		log.debug("<<< Exiting collectFromPigeonHoles(array={},pigeonHoles={})", array, pigeonHoles);
    }
}
