package com.thealgorithms.sorts;

import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BeadSort {
	private static final Logger log = LoggerFactory.getLogger(BeadSort.class);
    private enum BeadState { BEAD, EMPTY }

    /**
     * Sorts the given array using the BeadSort algorithm.
     *
     * @param array The array of non-negative integers to be sorted.
     * @return The sorted array.
     * @throws IllegalArgumentException If the array contains negative numbers.
     */
    public int[] sort(int[] array) {
		log.debug(">>> Entering sort(array={})", array);
        allInputsMustBeNonNegative(array);
		log.debug("<<< Exiting sort(array={})", array);
        return extractSortedFromGrid(fillGrid(array));
    }

    private void allInputsMustBeNonNegative(final int[] array) {
		log.debug(">>> Entering allInputsMustBeNonNegative(array={})", array);
        if (Arrays.stream(array).anyMatch(s -> s < 0)) {
			log.warn("Throwing IllegalArgumentException from allInputsMustBeNonNegative(array={})", array);
		log.debug("<<< Exiting allInputsMustBeNonNegative(array={})", array);
            throw new IllegalArgumentException("BeadSort cannot sort negative numbers.");
        }
    }

    private BeadState[][] fillGrid(final int[] array) {
		log.debug(">>> Entering fillGrid(array={})", array);
        final var maxValue = Arrays.stream(array).max().orElse(0);
        var grid = getEmptyGrid(array.length, maxValue);
		log.debug("fillGrid(array={}): grid → {}", array, grid);
		log.debug("fillGrid(array={}): maxValue → {}", array, maxValue);

        int[] count = new int[maxValue];
        for (int i = 0, arrayLength = array.length; i < arrayLength; i++) {
            int k = 0;
            for (int j = 0; j < array[i]; j++) {
                grid[count[maxValue - k - 1]++][k] = BeadState.BEAD;
                k++;
            }
        }
		log.debug("<<< Exiting fillGrid(array={})", array);
        return grid;
    }

    private BeadState[][] getEmptyGrid(final int arrayLength, final int maxValue) {
		log.debug(">>> Entering getEmptyGrid(arrayLength={},maxValue={})", arrayLength, maxValue);
        BeadState[][] grid = new BeadState[arrayLength][maxValue];
        for (int i = 0; i < arrayLength; i++) {
            for (int j = 0; j < maxValue; j++) {
                grid[i][j] = BeadState.EMPTY;
            }
        }

		log.debug("<<< Exiting getEmptyGrid(arrayLength={},maxValue={})", arrayLength, maxValue);
        return grid;
    }

    private int[] extractSortedFromGrid(final BeadState[][] grid) {
		log.debug(">>> Entering extractSortedFromGrid(grid={})", grid);
        int[] sorted = new int[grid.length];
        for (int i = 0; i < grid.length; i++) {
            int k = 0;
            for (int j = 0; j < grid[grid.length - 1 - i].length && grid[grid.length - 1 - i][j] == BeadState.BEAD; j++) {
                k++;
            }
            sorted[i] = k;
        }
		log.debug("<<< Exiting extractSortedFromGrid(grid={})", grid);
        return sorted;
    }
}
