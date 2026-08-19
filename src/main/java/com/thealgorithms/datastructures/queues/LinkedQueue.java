package com.thealgorithms.datastructures.queues;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LinkedQueue<T> implements Iterable<T> {
private static final Logger log = LoggerFactory.getLogger(LinkedQueue.class);

    /**
     * Node class representing each element in the queue.
     */
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
			log.debug(">>> Entering Node(data={})", data);
            this.data = data;
			log.debug("Node(data={}): this.data → {}", data, this.data);
            this.next = null;
			log.debug("<<< Exiting Node(data={})", data);
        }
    }

    private Node<T> front; // Front of the queue
    private Node<T> rear; // Rear of the queue
    private int size; // Size of the queue

    /**
     * Initializes an empty LinkedQueue.
     */
    public LinkedQueue() {
		log.debug(">>> Entering LinkedQueue()");
        front = null;
        rear = null;
		log.debug("LinkedQueue(): rear → {}", rear);
        size = 0;
		log.debug("<<< Exiting LinkedQueue()");
    }

    /**
     * Checks if the queue is empty.
     *
     * @return true if the queue is empty, otherwise false.
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return size == 0;
    }

    /**
     * Adds an element to the rear of the queue.
     *
     * @param data the element to insert.
     * @throws IllegalArgumentException if data is null.
     */
    public void enqueue(T data) {
		log.debug(">>> Entering enqueue(data={})", data);
        if (data == null) {
			log.warn("Throwing IllegalArgumentException from enqueue(data={})", data);
            throw new IllegalArgumentException("Cannot enqueue null data");
        }

        Node<T> newNode = new Node<>(data);
		log.debug("enqueue(data={}): newNode → {}", data, newNode);

        if (isEmpty()) {
            front = newNode;
			log.debug("enqueue(data={}): front → {}", data, front);
        } else {
            rear.next = newNode;
			log.debug("enqueue(data={}): rear.next → {}", data, rear.next);
        }
        rear = newNode;
		log.debug("enqueue(data={}): rear → {}", data, rear);
        size++;
		log.debug("<<< Exiting enqueue(data={})", data);
    }

    /**
     * Removes and returns the element at the front of the queue.
     *
     * @return the element at the front of the queue.
     * @throws NoSuchElementException if the queue is empty.
     */
    public T dequeue() {
		log.debug(">>> Entering dequeue()");
        if (isEmpty()) {
			log.warn("Throwing NoSuchElementException from dequeue()");
            throw new NoSuchElementException("Queue is empty");
        }

        T retValue = front.data;
        front = front.next;
		log.debug("dequeue(): front → {}", front);
        size--;

        if (isEmpty()) {
            rear = null;
			log.debug("dequeue(): rear → {}", rear);
        }

		log.debug("<<< Exiting dequeue()");
        return retValue;
    }

    /**
     * Returns the element at the front of the queue without removing it.
     *
     * @return the element at the front of the queue.
     * @throws NoSuchElementException if the queue is empty.
     */
    public T peekFront() {
		log.debug(">>> Entering peekFront()");
        if (isEmpty()) {
			log.warn("Throwing NoSuchElementException from peekFront()");
		log.debug("<<< Exiting peekFront()");
            throw new NoSuchElementException("Queue is empty");
        }
        return front.data;
    }

    /**
     * Returns the element at the rear of the queue without removing it.
     *
     * @return the element at the rear of the queue.
     * @throws NoSuchElementException if the queue is empty.
     */
    public T peekRear() {
		log.debug(">>> Entering peekRear()");
        if (isEmpty()) {
			log.warn("Throwing NoSuchElementException from peekRear()");
		log.debug("<<< Exiting peekRear()");
            throw new NoSuchElementException("Queue is empty");
        }
        return rear.data;
    }

    /**
     * Returns the element at the specified position (1-based index).
     *
     * @param pos the position to peek at (1-based index).
     * @return the element at the specified position.
     * @throws IndexOutOfBoundsException if the position is out of range.
     */
    public T peek(int pos) {
		log.debug(">>> Entering peek(pos={})", pos);
        if (pos < 1 || pos > size) {
			log.warn("Throwing IndexOutOfBoundsException from peek(pos={})", pos);
            throw new IndexOutOfBoundsException("Position " + pos + " out of range!");
        }

        Node<T> node = front;
		log.debug("peek(pos={}): node → {}", pos, node);
        for (int i = 1; i < pos; i++) {
            node = node.next;
        }
		log.debug("<<< Exiting peek(pos={})", pos);
        return node.data;
    }

    /**
     * Returns an iterator over the elements in the queue.
     *
     * @return an iterator over the elements in the queue.
     */
    @Override
    public Iterator<T> iterator() {
		log.debug(">>> Entering iterator()");
        return new Iterator<>() {
            private Node<T> current = front;

            @Override
            public boolean hasNext() {
				log.debug(">>> Entering hasNext()");
				log.debug("<<< Exiting hasNext()");
                return current != null;
            }

            @Override
            public T next() {
				log.debug(">>> Entering next()");
                if (!hasNext()) {
					log.warn("Throwing NoSuchElementException from next()");
                    throw new NoSuchElementException();
                }

                T data = current.data;
				log.debug("next(): data → {}", data);
                current = current.next;
				log.debug("next(): current → {}", current);
				log.debug("<<< Exiting next()");
                return data;
            }
        };
    }

    /**
     * Returns the size of the queue.
     *
     * @return the size of the queue.
     */
    public int size() {
		log.debug(">>> Entering size()");
		log.debug("<<< Exiting size()");
        return size;
    }

    /**
     * Clears all elements from the queue.
     */
    public void clear() {
		log.debug(">>> Entering clear()");
		log.debug("clear(): rear → {}", rear);
        front = null;
        rear = null;
        size = 0;
		log.debug("<<< Exiting clear()");
    }

    /**
     * Returns a string representation of the queue.
     *
     * @return a string representation of the queue.
     */
    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
        if (isEmpty()) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
		log.debug("toString(): sb → {}", sb);
        Node<T> current = front;
		log.debug("toString(): current → {}", current);
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append(']');
		log.debug("<<< Exiting toString()");
        return sb.toString();
    }
}
