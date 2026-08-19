package com.thealgorithms.datastructures.queues;

import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Reverse a queue using recursion.
 */
public final class ReverseQueueRecursion {
	private static final Logger log = LoggerFactory.getLogger(ReverseQueueRecursion.class);
    private ReverseQueueRecursion() {
		log.debug(">>> Entering ReverseQueueRecursion()");
        // private constructor to prevent instantiation
		log.debug("<<< Exiting ReverseQueueRecursion()");
    }

    /**
     * Reverses the given queue recursively.
     *
     * @param queue the queue to reverse
     * @param <T> the type of elements in the queue
     */
    public static <T> void reverseQueue(final Queue<T> queue) {
		log.debug(">>> Entering reverseQueue(queue={})", queue);
        if (queue == null || queue.isEmpty()) {
            return;
        }

        final T front = queue.poll();
		log.debug("reverseQueue(queue={}): front → {}", queue, front);
        reverseQueue(queue);
        queue.add(front);
		log.debug("<<< Exiting reverseQueue(queue={})", queue);
    }
}
