package com.thealgorithms.sorts;

import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Podshivalov Nikita (https://github.com/nikitap492)
 * @see SortAlgorithm
 */
public class BogoSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(BogoSort.class);

    private static final Random RANDOM = new Random();

    private static <T extends Comparable<T>> boolean isSorted(T[] array) {
		log.debug(">>> Entering isSorted(array={})", array);
        for (int i = 0; i < array.length - 1; i++) {
            if (SortUtils.less(array[i + 1], array[i])) {
                return false;
            }
        }
		log.debug("<<< Exiting isSorted(array={})", array);
        return true;
    }

    // Randomly shuffles the array
    private static <T> void nextPermutation(T[] array) {
		log.debug(">>> Entering nextPermutation(array={})", array);
        int length = array.length;

        for (int i = 0; i < array.length; i++) {
            int randomIndex = i + RANDOM.nextInt(length - i);
			log.debug("nextPermutation(array={}): randomIndex → {}", array, randomIndex);
            SortUtils.swap(array, randomIndex, i);
        }
		log.debug("<<< Exiting nextPermutation(array={})", array);
    }

    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        while (!isSorted(array)) {
            nextPermutation(array);
        }
		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    // Driver Program
    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        // Integer Input
        Integer[] integers = {4, 23, 6, 78, 1, 54, 231, 9, 12};

        BogoSort bogoSort = new BogoSort();
		log.debug("main(args={}): bogoSort → {}", args, bogoSort);

        // print a sorted array
        SortUtils.print(bogoSort.sort(integers));

        // String Input
        String[] strings = {"c", "a", "e", "b", "d"};

        SortUtils.print(bogoSort.sort(strings));
		log.debug("<<< Exiting main(args={})", args);
    }
}
