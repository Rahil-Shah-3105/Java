package com.thealgorithms.searches;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * LinearSearchThread is a multithreaded implementation of the linear search algorithm.
 * It creates multiple threads to search for a specific number in an array.
 *
 * <p>
 * The class generates an array of random integers, prompts the user to enter a number to search for,
 * and divides the array into four segments, each handled by a separate thread.
 * The threads run concurrently and search for the specified number within their designated segments.
 * Finally, it consolidates the results to determine if the number was found.
 * </p>
 *
 * <p>
 * Example usage:
 * 1. The program will output the generated array.
 * 2. The user will be prompted to input a number to search for.
 * 3. The program will display whether the number was found in the array.
 * </p>
 */
public final class LinearSearchThread {
    private LinearSearchThread() {
	log.debug(">>> Entering LinearSearchThread()");
    }
}

/**
 * The Searcher class extends Thread and is responsible for searching for a specific
 * number in a segment of an array.
 */
class Searcher extends Thread {
	private static final Logger log = LoggerFactory.getLogger(LinearSearchThread.class);
    private final int[] arr; // The array to search in
    private final int left; // Starting index of the segment
    private final int right; // Ending index of the segment
    private final int x; // The number to search for
    private boolean found; // Result flag

    /**
     * Constructor to initialize the Searcher.
     *
     * @param arr The array to search in
     * @param left The starting index of the segment
     * @param right The ending index of the segment
     * @param x The number to search for
     */
    Searcher(int[] arr, int left, int right, int x) {
		log.debug(">>> Entering Searcher(arr={},left={},right={},x={})", arr, left, right, x);
        this.arr = arr;
		log.debug("Searcher(arr={},left={},right={},x={}): this.arr → {}", arr, left, right, x, this.arr);
        this.left = left;
        this.right = right;
        this.x = x;
		log.debug("<<< Exiting Searcher(arr={},left={},right={},x={})", arr, left, right, x);
    }

    /**
     * The run method for the thread, performing the linear search in its segment.
     */
    @Override
    public void run() {
		log.debug(">>> Entering run()");
        int k = left;
        found = false;
        while (k < right && !found) {
			log.debug("run(): found → {}", found);
            if (arr[k++] == x) {
                found = true;
            }
        }
		log.debug("<<< Exiting run()");
    }

    /**
     * Returns whether the number was found in the segment.
     *
     * @return true if the number was found, false otherwise
     */
    boolean getResult() {
		log.debug(">>> Entering getResult()");
		log.debug("<<< Exiting getResult()");
        return found;
    }
}
