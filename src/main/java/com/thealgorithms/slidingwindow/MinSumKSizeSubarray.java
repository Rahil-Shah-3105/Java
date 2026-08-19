package com.thealgorithms.slidingwindow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 * The Sliding Window algorithm is used to find the minimum sum of a subarray
 * of a fixed size k within a given array.
 *
 * <p>
 * Worst-case performance O(n)
 * Best-case performance O(n)
 * Average performance O(n)
 * Worst-case space complexity O(1)
 *
 * This class provides a static method to find the minimum sum of a subarray
 * with a specified length k.
 *
 * @author Rashi Dashore (https://github.com/rashi07dashore)
 */
public final class MinSumKSizeSubarray {
private static final Logger log = LoggerFactory.getLogger(MinSumKSizeSubarray.class);

    // Prevent instantiation
    private MinSumKSizeSubarray() {
	log.debug(">>> Entering MinSumKSizeSubarray()");
    }

    /**
     * This method finds the minimum sum of a subarray of a given size k.
     *
     * @param arr is the input array where the minimum sum needs to be found
     * @param k   is the size of the subarray
     * @return the minimum sum of the subarray of size k
     */
    public static int minSumKSizeSubarray(int[] arr, int k) {
		log.debug(">>> Entering minSumKSizeSubarray(arr={},k={})", arr, k);
        if (arr.length < k) {
            return -1; // Edge case: not enough elements
        }

        int minSum;
        int windowSum = 0;

        // Calculate the sum of the first window
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        minSum = windowSum;

		log.debug("minSumKSizeSubarray(arr={},k={}): minSum → {}", arr, k, minSum);
        // Slide the window across the array
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k];
            minSum = Math.min(minSum, windowSum);
        }
		log.debug("<<< Exiting minSumKSizeSubarray(arr={},k={})", arr, k);
        return minSum;
    }
}
