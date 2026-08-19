package com.thealgorithms.maths;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Use a quicksort-based approach to identify the k-th largest or k-th max element within the provided array.
 */
public final class FindKthNumber {
	private static final Logger log = LoggerFactory.getLogger(FindKthNumber.class);
    private FindKthNumber() {
	log.debug(">>> Entering FindKthNumber()");
    }

    private static final Random RANDOM = new Random();

    public static int findKthMax(int[] array, int k) {
		log.debug(">>> Entering findKthMax(array={},k={})", array, k);
        if (k <= 0 || k > array.length) {
			log.warn("Throwing IllegalArgumentException from findKthMax(array={},k={})", array, k);
		log.debug("<<< Exiting findKthMax(array={},k={})", array, k);
            throw new IllegalArgumentException("k must be between 1 and the size of the array");
        }

        // Convert k-th largest to index for QuickSelect
        return quickSelect(array, 0, array.length - 1, array.length - k);
    }

    private static int quickSelect(int[] array, int left, int right, int kSmallest) {
		log.debug(">>> Entering quickSelect(array={},left={},right={},kSmallest={})", array, left, right, kSmallest);
        if (left == right) {
            return array[left];
        }

        // Randomly select a pivot index
        int pivotIndex = left + RANDOM.nextInt(right - left + 1);
        pivotIndex = partition(array, left, right, pivotIndex);
		log.debug("quickSelect(array={},left={},right={},kSmallest={}): pivotIndex → {}", array, left, right, kSmallest, pivotIndex);

        if (kSmallest == pivotIndex) {
            return array[kSmallest];
        } else if (kSmallest < pivotIndex) {
            return quickSelect(array, left, pivotIndex - 1, kSmallest);
        } else {
			log.debug("<<< Exiting quickSelect(array={},left={},right={},kSmallest={})", array, left, right, kSmallest);
            return quickSelect(array, pivotIndex + 1, right, kSmallest);
        }
    }

    private static int partition(int[] array, int left, int right, int pivotIndex) {
		log.debug(">>> Entering partition(array={},left={},right={},pivotIndex={})", array, left, right, pivotIndex);
        int pivotValue = array[pivotIndex];
        // Move pivot to end
        swap(array, pivotIndex, right);
        int storeIndex = left;

        // Move all smaller elements to the left
        for (int i = left; i < right; i++) {
            if (array[i] < pivotValue) {
                swap(array, storeIndex, i);
                storeIndex++;
            }
        }

        // Move pivot to its final place
        swap(array, storeIndex, right);
		log.debug("<<< Exiting partition(array={},left={},right={},pivotIndex={})", array, left, right, pivotIndex);
        return storeIndex;
    }

    private static void swap(int[] array, int i, int j) {
		log.debug(">>> Entering swap(array={},i={},j={})", array, i, j);
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
		log.debug("<<< Exiting swap(array={},i={},j={})", array, i, j);
    }

    public static int findKthMaxUsingHeap(int[] array, int k) {
		log.debug(">>> Entering findKthMaxUsingHeap(array={},k={})", array, k);
        if (k <= 0 || k > array.length) {
			log.warn("Throwing IllegalArgumentException from findKthMaxUsingHeap(array={},k={})", array, k);
            throw new IllegalArgumentException("k must be between 1 and the size of the array");
        }
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // using max-heap to store numbers.
		log.debug("findKthMaxUsingHeap(array={},k={}): maxHeap → {}", array, k, maxHeap);
        for (int num : array) {
            maxHeap.add(num);
        }
        while (k > 1) {
            maxHeap.poll(); // removing max number from heap
            k--;
        }
		log.debug("<<< Exiting findKthMaxUsingHeap(array={},k={})", array, k);
        return maxHeap.peek();
    }
}
