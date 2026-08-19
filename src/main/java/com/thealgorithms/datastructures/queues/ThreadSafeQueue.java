package com.thealgorithms.datastructures.queues;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @brief Thread-safe bounded queue implementation using ReentrantLock and Condition variables
 * @details A blocking queue that supports multiple producers and consumers.
 * Uses a circular buffer internally with lock-based synchronization to ensure
 * thread safety. Producers block when the queue is full, and consumers block
 * when the queue is empty.
 * @see <a href="https://en.wikipedia.org/wiki/Producer%E2%80%93consumer_problem">Producer-Consumer Problem</a>
 */
public class ThreadSafeQueue<T> {
private static final Logger log = LoggerFactory.getLogger(ThreadSafeQueue.class);

    private final Object[] buffer;
    private final int capacity;
    private int head;
    private int tail;
    private int count;
    private final ReentrantLock lock;
    private final Condition notFull;
    private final Condition notEmpty;

    /**
     * @brief Constructs a ThreadSafeQueue with the specified capacity
     * @param capacity the maximum number of elements the queue can hold
     * @throws IllegalArgumentException if capacity is less than or equal to zero
     */
    public ThreadSafeQueue(int capacity) {
		log.debug(">>> Entering ThreadSafeQueue(capacity={})", capacity);
        if (capacity <= 0) {
			log.warn("Throwing IllegalArgumentException from ThreadSafeQueue(capacity={})", capacity);
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        this.capacity = capacity;
        this.buffer = new Object[capacity];
		log.debug("ThreadSafeQueue(capacity={}): this.capacity → {}", capacity, this.capacity);
        this.head = 0;
        this.tail = 0;
		log.debug("ThreadSafeQueue(capacity={}): this.buffer → {}", capacity, this.buffer);
        this.count = 0;
        this.lock = new ReentrantLock();
		log.debug("ThreadSafeQueue(capacity={}): this.head → {}", capacity, this.head);
        this.notFull = lock.newCondition();
        this.notEmpty = lock.newCondition();
		log.debug("<<< Exiting ThreadSafeQueue(capacity={})", capacity);
    }

    /**
     * @brief Adds an element to the tail of the queue, blocking if full
     * @param item the element to add
     * @throws InterruptedException if the thread is interrupted while waiting
     * @throws IllegalArgumentException if the item is null
     */
    public void enqueue(T item) throws InterruptedException {
		log.debug(">>> Entering enqueue(item={})", item);
        if (item == null) {
			log.warn("Throwing IllegalArgumentException from enqueue(item={})", item);
            throw new IllegalArgumentException("Cannot enqueue null item.");
        }

        lock.lock();
        try {
            while (count == capacity) {
                notFull.await();
            }
            buffer[tail] = item;
            tail = (tail + 1) % capacity;
            count++;
			log.debug("enqueue(item={}): tail → {}", item, tail);
            notEmpty.signalAll();
        } finally {
            lock.unlock();
        }
		log.debug("<<< Exiting enqueue(item={})", item);
    }

    /**
     * @brief Removes and returns the element at the head of the queue, blocking if empty
     * @return the element at the head of the queue
     * @throws InterruptedException if the thread is interrupted while waiting
     */
    @SuppressWarnings("unchecked")
    public T dequeue() throws InterruptedException {
		log.debug(">>> Entering dequeue()");
        lock.lock();
        try {
            while (count == 0) {
                notEmpty.await();
            }
            T item = (T) buffer[head];
			log.debug("dequeue(): item → {}", item);
            buffer[head] = null;
            head = (head + 1) % capacity;
            count--;
			log.debug("dequeue(): head → {}", head);
            notFull.signalAll();
			log.debug("<<< Exiting dequeue()");
            return item;
        } finally {
            lock.unlock();
        }
    }

    /**
     * @brief Adds an element to the tail of the queue without blocking
     * @param item the element to add
     * @return true if the element was added, false if the queue was full
     * @throws IllegalArgumentException if the item is null
     */
    public boolean offer(T item) {
		log.debug(">>> Entering offer(item={})", item);
        if (item == null) {
			log.warn("Throwing IllegalArgumentException from offer(item={})", item);
            throw new IllegalArgumentException("Cannot enqueue null item.");
        }

        lock.lock();
        try {
            if (count == capacity) {
                return false;
            }
            buffer[tail] = item;
            tail = (tail + 1) % capacity;
            count++;
			log.debug("offer(item={}): tail → {}", item, tail);
            notEmpty.signalAll();
			log.debug("<<< Exiting offer(item={})", item);
            return true;
        } finally {
            lock.unlock();
        }
    }

    /**
     * @brief Removes and returns the element at the head without blocking
     * @return the element at the head, or null if the queue is empty
     */
    @SuppressWarnings("unchecked")
    public T poll() {
		log.debug(">>> Entering poll()");
        lock.lock();
        try {
            if (count == 0) {
                return null;
            }
            T item = (T) buffer[head];
			log.debug("poll(): item → {}", item);
            buffer[head] = null;
            head = (head + 1) % capacity;
            count--;
			log.debug("poll(): head → {}", head);
            notFull.signalAll();
			log.debug("<<< Exiting poll()");
            return item;
        } finally {
            lock.unlock();
        }
    }

    /**
     * @brief Returns the number of elements in the queue
     * @return the current size of the queue
     */
    public int size() {
		log.debug(">>> Entering size()");
        lock.lock();
        try {
			log.debug("<<< Exiting size()");
            return count;
        } finally {
            lock.unlock();
        }
    }

    /**
     * @brief Checks if the queue is empty
     * @return true if the queue contains no elements
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
        lock.lock();
        try {
			log.debug("<<< Exiting isEmpty()");
            return count == 0;
        } finally {
            lock.unlock();
        }
    }

    /**
     * @brief Checks if the queue is full
     * @return true if the queue has reached its capacity
     */
    public boolean isFull() {
		log.debug(">>> Entering isFull()");
        lock.lock();
        try {
			log.debug("<<< Exiting isFull()");
            return count == capacity;
        } finally {
            lock.unlock();
        }
    }

    /**
     * @brief Returns the maximum capacity of the queue
     * @return the capacity
     */
    public int capacity() {
		log.debug(">>> Entering capacity()");
		log.debug("<<< Exiting capacity()");
        return capacity;
    }
}
