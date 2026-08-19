package com.thealgorithms.slidingwindow;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Counts the number of distinct elements in every window of size k.
 *
 * @see <a href="https://www.geeksforgeeks.org/count-distinct-elements-in-every-window-of-size-k/">Reference</a>
 */
public final class CountDistinctElementsInWindow {
private static final Logger log = LoggerFactory.getLogger(CountDistinctElementsInWindow.class);

    private CountDistinctElementsInWindow() {
	log.debug(">>> Entering CountDistinctElementsInWindow()");
    }

    /**
     * Returns an array where each element is the count of distinct
     * elements in the corresponding window of size k.
     *
     * @param arr the input array
     * @param k   the window size
     * @return array of distinct element counts per window
     */
    public static int[] countDistinct(int[] arr, int k) {
		log.debug(">>> Entering countDistinct(arr={},k={})", arr, k);
        if (arr == null || arr.length == 0 || k <= 0 || k > arr.length) {
			log.warn("Throwing IllegalArgumentException from countDistinct(arr={},k={})", arr, k);
            throw new IllegalArgumentException("Invalid input");
        }

        int n = arr.length;
        int[] result = new int[n - k + 1];
        Map<Integer, Integer> freqMap = new HashMap<>();
		log.debug("countDistinct(arr={},k={}): freqMap → {}", arr, k, freqMap);

        for (int i = 0; i < k; i++) {
            freqMap.merge(arr[i], 1, Integer::sum);
        }
        result[0] = freqMap.size();

        for (int i = k; i < n; i++) {
            freqMap.merge(arr[i], 1, Integer::sum);

            int outgoing = arr[i - k];

            Integer count = freqMap.get(outgoing);
			log.debug("countDistinct(arr={},k={}): count → {}", arr, k, count);
            if (count != null) {
                if (count == 1) {
                    freqMap.remove(outgoing);
                } else {
                    freqMap.put(outgoing, count - 1);
                }
            }

            result[i - k + 1] = freqMap.size();
        }

		log.debug("<<< Exiting countDistinct(arr={},k={})", arr, k);
        return result;
    }
}
