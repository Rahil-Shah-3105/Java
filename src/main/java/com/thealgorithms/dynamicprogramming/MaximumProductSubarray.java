package com.thealgorithms.dynamicprogramming;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The MaximumProductSubarray class implements the algorithm to find the
 * maximum product of a contiguous subarray within a given array of integers.
 *
 * <p>Given an array of integers (which may contain positive numbers, negative
 * numbers, and zeros), this algorithm finds the contiguous subarray that has
 * the largest product. The algorithm handles negative numbers efficiently by
 * tracking both maximum and minimum products, since a negative number can turn
 * a minimum product into a maximum product.</p>
 *
 * <p>This implementation uses a dynamic programming approach that runs in O(n)
 * time complexity and O(1) space complexity, making it highly efficient for
 * large arrays.</p>
 */
public final class MaximumProductSubarray {
private static final Logger log = LoggerFactory.getLogger(MaximumProductSubarray.class);

    private MaximumProductSubarray() {
		log.debug(">>> Entering MaximumProductSubarray()");
        // Prevent instantiation
		log.debug("<<< Exiting MaximumProductSubarray()");
    }

    /**
     * Finds the maximum product of any contiguous subarray in the given array.
     *
     * @param nums an array of integers which may contain positive, negative,
     *             and zero values.
     * @return the maximum product of a contiguous subarray. Returns 0 if the
     *         array is null or empty.
     */
    public static int maxProduct(int[] nums) {
		log.debug(">>> Entering maxProduct(nums={})", nums);
        if (nums == null || nums.length == 0) {
            return 0;
        }

        long maxProduct = nums[0];
		log.debug("maxProduct(nums={}): maxProduct → {}", nums, maxProduct);
        long currentMax = nums[0];
		log.debug("maxProduct(nums={}): currentMax → {}", nums, currentMax);
        long currentMin = nums[0];
		log.debug("maxProduct(nums={}): currentMin → {}", nums, currentMin);

        for (int i = 1; i < nums.length; i++) {
            // Swap currentMax and currentMin if current number is negative
            if (nums[i] < 0) {
                long temp = currentMax;
                currentMax = currentMin;
                currentMin = temp;
            }

            // Update currentMax and currentMin
            currentMax = Math.max(nums[i], currentMax * nums[i]);
            currentMin = Math.min(nums[i], currentMin * nums[i]);

            // Update global max product
            maxProduct = Math.max(maxProduct, currentMax);
        }

		log.debug("<<< Exiting maxProduct(nums={})", nums);
        return (int) maxProduct;
    }
}
