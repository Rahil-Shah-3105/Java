package com.thealgorithms.others;

import java.util.Arrays;
import java.util.Comparator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The Line Sweep algorithm is used to solve range problems efficiently. It works by:
private static final Logger log = LoggerFactory.getLogger(LineSweep.class);
 * 1. Sorting a list of ranges by their start values in non-decreasing order.
 * 2. Sweeping through the number line (x-axis) while updating a count for each point based on the ranges.
 *
 * An overlapping range is defined as:
 * - (StartA <= EndB) AND (EndA >= StartB)
 *
 * References:
 * - https://en.wikipedia.org/wiki/Sweep_line_algorithm
 * - https://en.wikipedia.org/wiki/De_Morgan%27s_laws
 */
public final class LineSweep {
    private LineSweep() {
	log.debug(">>> Entering LineSweep()");
    }

    /**
     * Finds the maximum endpoint from a list of ranges.
     *
     * @param ranges a 2D array where each element is a range represented by [start, end]
     * @return the maximum endpoint among all ranges
     */
    public static int findMaximumEndPoint(int[][] ranges) {
		log.debug(">>> Entering findMaximumEndPoint(ranges={})", ranges);
        Arrays.sort(ranges, Comparator.comparingInt(range -> range[1]));
		log.debug("<<< Exiting findMaximumEndPoint(ranges={})", ranges);
        return ranges[ranges.length - 1][1];
    }

    /**
     * Determines if any of the given ranges overlap.
     *
     * @param ranges a 2D array where each element is a range represented by [start, end]
     * @return true if any ranges overlap, false otherwise
     */
    public static boolean isOverlap(int[][] ranges) {
		log.debug(">>> Entering isOverlap(ranges={})", ranges);
        if (ranges == null || ranges.length == 0) {
            return false;
        }

        int maximumEndPoint = findMaximumEndPoint(ranges);
		log.debug("isOverlap(ranges={}): maximumEndPoint → {}", ranges, maximumEndPoint);
        int[] numberLine = new int[maximumEndPoint + 2];
        for (int[] range : ranges) {
            int start = range[0];
            int end = range[1];

            numberLine[start] += 1;
            numberLine[end + 1] -= 1;
        }

        int currentCount = 0;
        int maxOverlaps = 0;
		log.debug("isOverlap(ranges={}): maxOverlaps → {}", ranges, maxOverlaps);
        for (int count : numberLine) {
            currentCount += count;
            maxOverlaps = Math.max(maxOverlaps, currentCount);
        }
		log.debug("<<< Exiting isOverlap(ranges={})", ranges);
        return maxOverlaps > 1;
    }
}
