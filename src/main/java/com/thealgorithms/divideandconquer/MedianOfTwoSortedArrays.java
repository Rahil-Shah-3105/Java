package com.thealgorithms.divideandconquer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MedianOfTwoSortedArrays {
private static final Logger log = LoggerFactory.getLogger(MedianOfTwoSortedArrays.class);

    private MedianOfTwoSortedArrays() {
	log.debug(">>> Entering MedianOfTwoSortedArrays()");
    }

    /**
     * Finds the median of two sorted arrays in logarithmic time.
     *
     * @param nums1 the first sorted array
     * @param nums2 the second sorted array
     * @return the median of the combined sorted array
     * @throws IllegalArgumentException if the input arrays are not sorted
     */
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
		log.debug(">>> Entering findMedianSortedArrays(nums1={},nums2={})", nums1, nums2);
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1); // Ensure nums1 is the smaller array
        }

        int m = nums1.length;
        int n = nums2.length;
        int low = 0;
		log.debug("findMedianSortedArrays(nums1={},nums2={}): low → {}", nums1, nums2, low);
        int high = m;
		log.debug("findMedianSortedArrays(nums1={},nums2={}): high → {}", nums1, nums2, high);
        while (low <= high) {
            int partition1 = (low + high) / 2; // Partition in the first array
			log.debug("findMedianSortedArrays(nums1={},nums2={}): partition1 → {}", nums1, nums2, partition1);
            int partition2 = (m + n + 1) / 2 - partition1; // Partition in the second array
			log.debug("findMedianSortedArrays(nums1={},nums2={}): partition2 → {}", nums1, nums2, partition2);

            int maxLeft1 = (partition1 == 0) ? Integer.MIN_VALUE : nums1[partition1 - 1];
            int minRight1 = (partition1 == m) ? Integer.MAX_VALUE : nums1[partition1];
			log.debug("findMedianSortedArrays(nums1={},nums2={}): maxLeft1 → {}", nums1, nums2, maxLeft1);
            int maxLeft2 = (partition2 == 0) ? Integer.MIN_VALUE : nums2[partition2 - 1];
            int minRight2 = (partition2 == n) ? Integer.MAX_VALUE : nums2[partition2];
			log.debug("findMedianSortedArrays(nums1={},nums2={}): minRight1 → {}", nums1, nums2, minRight1);

            // Check if partition is valid
			log.debug("findMedianSortedArrays(nums1={},nums2={}): maxLeft2 → {}", nums1, nums2, maxLeft2);
            if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {
                // If combined array length is odd
				log.debug("findMedianSortedArrays(nums1={},nums2={}): minRight2 → {}", nums1, nums2, minRight2);
                if (((m + n) & 1) == 1) {
                    return Math.max(maxLeft1, maxLeft2);
                }
                // If combined array length is even
                else {
					log.debug("<<< Exiting findMedianSortedArrays(nums1={},nums2={})", nums1, nums2);
                    return (Math.max(maxLeft1, maxLeft2) + Math.min(minRight1, minRight2)) / 2.0;
                }
            } else if (maxLeft1 > minRight2) {
                high = partition1 - 1;
            } else {
                low = partition1 + 1;
            }
        }

        throw new IllegalArgumentException("Input arrays are not sorted");
    }
}
