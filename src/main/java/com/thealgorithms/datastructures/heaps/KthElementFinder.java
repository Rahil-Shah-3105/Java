
package com.thealgorithms.datastructures.heaps;

import java.util.PriorityQueue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class provides methods to find the Kth largest or Kth smallest element
 * in an array using heaps. It leverages a min-heap to find the Kth largest element
 * and a max-heap to find the Kth smallest element efficiently.
 *
 * @author Hardvan
 */
public final class KthElementFinder {
	private static final Logger log = LoggerFactory.getLogger(KthElementFinder.class);
    private KthElementFinder() {
	log.debug(">>> Entering KthElementFinder()");
    }

    /**
     * Finds the Kth largest element in the given array.
     * Uses a min-heap of size K to track the largest K elements.
     *
     * Time Complexity: O(n * log(k)), where n is the size of the input array.
     * Space Complexity: O(k), as we maintain a heap of size K.
     *
     * @param nums the input array of integers
     * @param k the desired Kth position (1-indexed, i.e., 1 means the largest element)
     * @return the Kth largest element in the array
     */
    public static int findKthLargest(int[] nums, int k) {
		log.debug(">>> Entering findKthLargest(nums={},k={})", nums, k);
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);
        for (int num : nums) {
			log.debug("findKthLargest(nums={},k={}): minHeap → {}", nums, k, minHeap);
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
		log.debug("<<< Exiting findKthLargest(nums={},k={})", nums, k);
        return minHeap.peek();
    }

    /**
     * Finds the Kth smallest element in the given array.
     * Uses a max-heap of size K to track the smallest K elements.
     *
     * Time Complexity: O(n * log(k)), where n is the size of the input array.
     * Space Complexity: O(k), as we maintain a heap of size K.
     *
     * @param nums the input array of integers
     * @param k the desired Kth position (1-indexed, i.e., 1 means the smallest element)
     * @return the Kth smallest element in the array
     */
    public static int findKthSmallest(int[] nums, int k) {
		log.debug(">>> Entering findKthSmallest(nums={},k={})", nums, k);
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        for (int num : nums) {
			log.debug("findKthSmallest(nums={},k={}): maxHeap → {}", nums, k, maxHeap);
            maxHeap.offer(num);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }
		log.debug("<<< Exiting findKthSmallest(nums={},k={})", nums, k);
        return maxHeap.peek();
    }
}
