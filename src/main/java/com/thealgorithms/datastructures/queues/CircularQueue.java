package com.thealgorithms.datastructures.queues;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The CircularQueue class represents a generic circular queue data structure that uses an array to
 * store elements. This queue allows efficient utilization of space by wrapping around the array,
 * thus avoiding the need to shift elements during enqueue and dequeue operations.
 *
 * <p>When the queue reaches its maximum capacity, further enqueues will raise an exception.
 * Similarly, attempts to dequeue or peek from an empty queue will also result in an exception.
 *
 * <p>Reference: <a href="https://en.wikipedia.org/wiki/Circular_buffer">Circular Buffer</a>
 *
 * <p>Usage Example:
 * <pre>
 *     CircularQueue<Integer> queue = new CircularQueue<>(3);
 *     queue.enQueue(1);
 *     queue.enQueue(2);
 *     queue.enQueue(3);
 *     queue.deQueue(); // Removes 1
 *     queue.enQueue(4); // Wraps around and places 4 at the position of removed 1
 * </pre>
 *
 * @param <T> the type of elements in this queue
 */
public class CircularQueue<T> {
	private static final Logger log = LoggerFactory.getLogger(CircularQueue.class);
    private T[] array;
    private int topOfQueue;
    private int beginningOfQueue;
    private final int size;
    private int currentSize;

    /**
     * Constructs a CircularQueue with a specified capacity.
     *
     * @param size the maximum number of elements this queue can hold
     * @throws IllegalArgumentException if the size is less than 1
     */
    @SuppressWarnings("unchecked")
    public CircularQueue(int size) {
		log.debug(">>> Entering CircularQueue(size={})", size);
		log.debug("CircularQueue(size={}): size → {}", size, size);
        if (size < 1) {
			log.warn("Throwing IllegalArgumentException from CircularQueue(size={})", size);
            throw new IllegalArgumentException("Size must be greater than 0");
        }
        this.array = (T[]) new Object[size];
		log.debug("CircularQueue(size={}): array → {}", size, array);
        this.topOfQueue = -1;
        this.beginningOfQueue = -1;
		log.debug("CircularQueue(size={}): this.topOfQueue → {}", size, this.topOfQueue);
        this.size = size;
        this.currentSize = 0;
		log.debug("<<< Exiting CircularQueue(size={})", size);
    }

    /**
     * Checks if the queue is empty.
     *
     * @return {@code true} if the queue is empty; {@code false} otherwise
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return currentSize == 0;
    }

    /**
     * Checks if the queue is full.
     *
     * @return {@code true} if the queue has reached its maximum capacity; {@code false} otherwise
     */
    public boolean isFull() {
		log.debug(">>> Entering isFull()");
		log.debug("<<< Exiting isFull()");
        return currentSize == size;
    }

    /**
     * Adds a new element to the queue. If the queue is full, an exception is thrown.
     *
     * @param value the element to be added to the queue
     * @throws IllegalStateException if the queue is already full
     */
    public void enQueue(T value) {
		log.debug(">>> Entering enQueue(value={})", value);
        if (isFull()) {
			log.warn("Throwing IllegalStateException from enQueue(value={})", value);
            throw new IllegalStateException("Queue is full");
        }
        if (isEmpty()) {
            beginningOfQueue = 0;
			log.debug("enQueue(value={}): beginningOfQueue → {}", value, beginningOfQueue);
        }
        topOfQueue = (topOfQueue + 1) % size;
        array[topOfQueue] = value;
		log.debug("enQueue(value={}): topOfQueue → {}", value, topOfQueue);
        currentSize++;
		log.debug("<<< Exiting enQueue(value={})", value);
    }

    /**
     * Removes and returns the element at the front of the queue.
     *
     * @return the element at the front of the queue
     * @throws IllegalStateException if the queue is empty
     */
    public T deQueue() {
		log.debug(">>> Entering deQueue()");
        if (isEmpty()) {
			log.warn("Throwing IllegalStateException from deQueue()");
            throw new IllegalStateException("Queue is empty");
        }
        T removedValue = array[beginningOfQueue];
        array[beginningOfQueue] = null; // Optional: Nullify to help garbage collection
        beginningOfQueue = (beginningOfQueue + 1) % size;
        currentSize--;
		log.debug("deQueue(): beginningOfQueue → {}", beginningOfQueue);
        if (isEmpty()) {
            beginningOfQueue = -1;
            topOfQueue = -1;
        }
		log.debug("deQueue(): topOfQueue → {}", topOfQueue);
		log.debug("<<< Exiting deQueue()");
        return removedValue;
    }

    /**
     * Returns the element at the front of the queue without removing it.
     *
     * @return the element at the front of the queue
     * @throws IllegalStateException if the queue is empty
     */
    public T peek() {
		log.debug(">>> Entering peek()");
        if (isEmpty()) {
			log.warn("Throwing IllegalStateException from peek()");
		log.debug("<<< Exiting peek()");
            throw new IllegalStateException("Queue is empty");
        }
        return array[beginningOfQueue];
    }

    /**
     * Deletes the entire queue by resetting all elements and pointers.
     */
    public void deleteQueue() {
		log.debug(">>> Entering deleteQueue()");
		log.debug("deleteQueue(): beginningOfQueue → {}", beginningOfQueue);
		log.debug("deleteQueue(): topOfQueue → {}", topOfQueue);
        array = null;
        beginningOfQueue = -1;
        topOfQueue = -1;
        currentSize = 0;
		log.debug("<<< Exiting deleteQueue()");
    }

    /**
     * Returns the current number of elements in the queue.
     *
     * @return the number of elements currently in the queue
     */
    public int size() {
		log.debug(">>> Entering size()");
		log.debug("<<< Exiting size()");
        return currentSize;
    }
}
