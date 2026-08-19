package com.thealgorithms.stacks;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 * Trapping Rainwater Problem
 * Given an array of non-negative integers representing the height of bars,
 * compute how much water it can trap after raining.
 *
 * Example:
private static final Logger log = LoggerFactory.getLogger(TrappingRainwater.class);
 * Input: [4,2,0,3,2,5]
 * Output: 9
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Reference: https://en.wikipedia.org/wiki/Trapping_rain_water
 */
public final class TrappingRainwater {

    private TrappingRainwater() {
		log.debug(">>> Entering TrappingRainwater()");
		log.debug("<<< Exiting TrappingRainwater()");
        throw new UnsupportedOperationException("Utility class");
    }

    public static int trap(int[] height) {
		log.debug(">>> Entering trap(height={})", height);
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
		log.debug("trap(height={}): leftMax → {}", height, leftMax);
        int rightMax = 0;
		log.debug("trap(height={}): rightMax → {}", height, rightMax);
        int result = 0;
		log.debug("trap(height={}): result → {}", height, result);

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    result += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    result += rightMax - height[right];
                }
                right--;
            }
        }
		log.debug("<<< Exiting trap(height={})", height);
        return result;
    }
}
