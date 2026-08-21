package com.thealgorithms.datastructures.crdt;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * G-Counter (Grow-only Counter) is a state-based CRDT (Conflict-free Replicated Data Type)
 * designed for tracking counts in a distributed and concurrent environment.
 * Each process maintains its own counter, allowing only increments. The total count
 * is obtained by summing individual process counts.
 * This implementation supports incrementing, querying the total count,
 * comparing with other G-Counters, and merging with another G-Counter
 * to compute the element-wise maximum.
 * (https://en.wikipedia.org/wiki/Conflict-free_replicated_data_type)
 *
 * @author itakurah (https://github.com/itakurah)
 */

class GCounter {
	private static final Logger log = LoggerFactory.getLogger(GCounter.class);
    private final Map<Integer, Integer> counterMap;
    private final int myId;
    private final int n;

    /**
     * Constructs a G-Counter for a cluster of n nodes.
     *
     * @param n The number of nodes in the cluster.
     */
    GCounter(int myId, int n) {
		log.debug(">>> Entering GCounter(myId={},n={})", myId, n);
        this.myId = myId;
        this.n = n;
		log.debug("GCounter(myId={},n={}): this.myId → {}", myId, n, this.myId);
        this.counterMap = new HashMap<>();

		log.debug("GCounter(myId={},n={}): this.n → {}", myId, n, this.n);
		log.debug("GCounter(myId={},n={}): counterMap → {}", myId, n, counterMap);
        for (int i = 0; i < n; i++) {
            counterMap.put(i, 0);
        }
		log.debug("<<< Exiting GCounter(myId={},n={})", myId, n);
    }

    /**
     * Increments the counter for the current node.
     */
    public void increment() {
		log.debug(">>> Entering increment()");
        counterMap.put(myId, counterMap.get(myId) + 1);
		log.debug("<<< Exiting increment()");
    }

    /**
     * Gets the total value of the counter by summing up values from all nodes.
     *
     * @return The total value of the counter.
     */
    public int value() {
		log.debug(">>> Entering value()");
        int sum = 0;
        for (int v : counterMap.values()) {
            sum += v;
        }
		log.debug("<<< Exiting value()");
        return sum;
    }

    /**
     * Compares the state of this G-Counter with another G-Counter.
     *
     * @param other The other G-Counter to compare with.
     * @return True if the state of this G-Counter is less than or equal to the state of the other G-Counter.
     */
    public boolean compare(GCounter other) {
		log.debug(">>> Entering compare(other={})", other);
        for (int i = 0; i < n; i++) {
            if (this.counterMap.get(i) > other.counterMap.get(i)) {
                return false;
            }
        }
		log.debug("<<< Exiting compare(other={})", other);
        return true;
    }

    /**
     * Merges the state of this G-Counter with another G-Counter.
     *
     * @param other The other G-Counter to merge with.
     */
    public void merge(GCounter other) {
		log.debug(">>> Entering merge(other={})", other);
        for (int i = 0; i < n; i++) {
            this.counterMap.put(i, Math.max(this.counterMap.get(i), other.counterMap.get(i)));
        }
		log.debug("<<< Exiting merge(other={})", other);
    }
}
