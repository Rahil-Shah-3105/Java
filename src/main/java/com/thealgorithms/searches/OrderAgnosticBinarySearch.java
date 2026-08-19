package com.thealgorithms.searches;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// URL: https://www.geeksforgeeks.org/order-agnostic-binary-search/

/* Order Agnostic Binary Search is an algorithm where we do not know whether the given
   sorted array is ascending or descending order.
   We declare a boolean variable to find whether the array is ascending order.
   In the while loop, we use the two pointer method (start and end) to get the middle element.
   if the middle element is equal to our target element, then that is the answer.
   If not, then we check if the array is ascending or descending order.
   Depending upon the condition, respective statements will be executed and we will get our answer.
 */

public final class OrderAgnosticBinarySearch {
	private static final Logger log = LoggerFactory.getLogger(OrderAgnosticBinarySearch.class);
    private OrderAgnosticBinarySearch() {
	log.debug(">>> Entering OrderAgnosticBinarySearch()");
    }

    static int binSearchAlgo(int[] arr, int start, int end, int target) {
	log.debug(">>> Entering binSearchAlgo(arr={},start={},end={},target={})", arr, start, end, target);

        // Checking whether the given array is ascending order
        boolean ascOrd = arr[start] < arr[end];

        while (start <= end) {
            int middle = start + (end - start) / 2;
			log.debug("binSearchAlgo(arr={},start={},end={},target={}): middle → {}", arr, start, end, target, middle);

            // Check if the desired element is present at the middle position
            if (arr[middle] == target) {
                return middle; // returns the index of the middle element
            }
            if (ascOrd) {
                // Ascending order
                if (arr[middle] < target) {
                    start = middle + 1;
                } else {
                    end = middle - 1;
					log.debug("binSearchAlgo(arr={},start={},end={},target={}): end → {}", arr, start, end, target, end);
                }
            } else {
                // Descending order
                if (arr[middle] > target) {
                    start = middle + 1;
                } else {
                    end = middle - 1;
                }
            }
        }
        // Element is not present
		log.debug("<<< Exiting binSearchAlgo(arr={},start={},end={},target={})", arr, start, end, target);
        return -1;
    }
}
