package com.thealgorithms.datastructures.queues;

import java.util.NoSuchElementException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A [deque](https://en.wikipedia.org/wiki/Double-ended_queue) is short for a
 * double ended queue pronounced "deck" and sometimes referred to as a head-tail
 * linked list. A deque is a data structure based on a doubly linked list, but
 * only supports adding and removal of nodes from the beginning and the end of
 * the list.
 *
 * @author [Ian Cowan](https://github.com/iccowan)
 */
public class Deque<T> {
private static final Logger log = LoggerFactory.getLogger(Deque.class);

    /**
     * Node for the deque
     */
    private static class DequeNode<S> {
        S val;
        DequeNode<S> next = null;
        DequeNode<S> prev = null;

        DequeNode(S val) {
			log.debug(">>> Entering DequeNode(val={})", val);
            this.val = val;
			log.debug("<<< Exiting DequeNode(val={})", val);
        }
    }

    private DequeNode<T> head = null;
    private DequeNode<T> tail = null;
    private int size = 0;

    /**
     * Adds the specified value to the head of the deque
     *
     * @param val Value to add to the deque
     */
    public void addFirst(T val) {
		log.debug(">>> Entering addFirst(val={})", val);
        DequeNode<T> newNode = new DequeNode<>(val);

		log.debug("addFirst(val={}): newNode → {}", val, newNode);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
			log.debug("addFirst(val={}): head → {}", val, head);
			log.debug("addFirst(val={}): tail → {}", val, tail);
			log.debug("addFirst(val={}): newNode.next → {}", val, newNode.next);
			log.debug("addFirst(val={}): head.prev → {}", val, head.prev);
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        size++;
		log.debug("<<< Exiting addFirst(val={})", val);
    }

    /**
     * Adds the specified value to the tail of the deque
     *
     * @param val Value to add to the deque
     */
    public void addLast(T val) {
		log.debug(">>> Entering addLast(val={})", val);
        DequeNode<T> newNode = new DequeNode<>(val);
        if (tail == null) {
			log.debug("addLast(val={}): newNode → {}", val, newNode);
            head = newNode;
			log.debug("addLast(val={}): head → {}", val, head);
            tail = newNode;
        } else {
			log.debug("addLast(val={}): tail → {}", val, tail);
			log.debug("addLast(val={}): tail.next → {}", val, tail.next);
            newNode.prev = tail;
			log.debug("addLast(val={}): newNode.prev → {}", val, newNode.prev);
            tail.next = newNode;
            tail = newNode;
        }
        size++;
		log.debug("<<< Exiting addLast(val={})", val);
    }

    /**
     * Removes and returns the first (head) value in the deque
     *
     * @return the value of the head of the deque
     * @throws NoSuchElementException if the deque is empty
     */
    public T pollFirst() {
		log.debug(">>> Entering pollFirst()");
        if (head == null) {
			log.warn("Throwing NoSuchElementException from pollFirst()");
            throw new NoSuchElementException("Deque is empty");
        }

        T oldHeadVal = head.val;
        if (head == tail) {
            head = null;
            tail = null;
			log.debug("pollFirst(): head → {}", head);
			log.debug("pollFirst(): tail → {}", tail);
        } else {
            head = head.next;
            head.prev = null;
        }
		log.debug("pollFirst(): head.prev → {}", head.prev);
        size--;
		log.debug("<<< Exiting pollFirst()");
        return oldHeadVal;
    }

    /**
     * Removes and returns the last (tail) value in the deque
     *
     * @return the value of the tail of the deque
     * @throws NoSuchElementException if the deque is empty
     */
    public T pollLast() {
		log.debug(">>> Entering pollLast()");
        if (tail == null) {
			log.warn("Throwing NoSuchElementException from pollLast()");
            throw new NoSuchElementException("Deque is empty");
        }

        T oldTailVal = tail.val;
        if (head == tail) {
            head = null;
			log.debug("pollLast(): head → {}", head);
            tail = null;
        } else {
            tail = tail.prev;
			log.debug("pollLast(): tail → {}", tail);
            tail.next = null;
        }
		log.debug("pollLast(): tail.next → {}", tail.next);
        size--;
		log.debug("<<< Exiting pollLast()");
        return oldTailVal;
    }

    /**
     * Returns the first (head) value of the deque WITHOUT removing
     *
     * @return the value of the head of the deque, or null if empty
     */
    public T peekFirst() {
		log.debug(">>> Entering peekFirst()");
		log.debug("<<< Exiting peekFirst()");
        return head != null ? head.val : null;
    }

    /**
     * Returns the last (tail) value of the deque WITHOUT removing
     *
     * @return the value of the tail of the deque, or null if empty
     */
    public T peekLast() {
		log.debug(">>> Entering peekLast()");
		log.debug("<<< Exiting peekLast()");
        return tail != null ? tail.val : null;
    }

    /**
     * Returns the size of the deque
     *
     * @return the size of the deque
     */
    public int size() {
		log.debug(">>> Entering size()");
		log.debug("<<< Exiting size()");
        return size;
    }

    /**
     * Returns whether or not the deque is empty
     *
     * @return whether or not the deque is empty
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return size == 0;
    }

    /**
     * Returns a stringified deque in a pretty form:
     *
     * <p>
     * Head -> 1 <-> 2 <-> 3 <- Tail
     *
     * @return the stringified deque
     */
    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
        StringBuilder dequeString = new StringBuilder("Head -> ");
        DequeNode<T> currNode = head;
		log.debug("toString(): currNode → {}", currNode);
		log.debug("toString(): dequeString → {}", dequeString);
        while (currNode != null) {
            dequeString.append(currNode.val);
            if (currNode.next != null) {
                dequeString.append(" <-> ");
            }
            currNode = currNode.next;
        }
        dequeString.append(" <- Tail");
		log.debug("<<< Exiting toString()");
        return dequeString.toString();
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        Deque<Integer> myDeque = new Deque<>();
        for (int i = 0; i < 42; i++) {
			log.debug("main(args={}): myDeque → {}", args, myDeque);
            if (i / 42.0 < 0.5) {
                myDeque.addFirst(i);
            } else {
                myDeque.addLast(i);
            }
        }

        System.out.println(myDeque);
        System.out.println("Size: " + myDeque.size());
        System.out.println();

        myDeque.pollFirst();
        myDeque.pollFirst();
        myDeque.pollLast();
        System.out.println(myDeque);
        System.out.println("Size: " + myDeque.size());
        System.out.println();

        int dequeSize = myDeque.size();
		log.debug("main(args={}): dequeSize → {}", args, dequeSize);
        for (int i = 0; i < dequeSize; i++) {
            int removing = -1;
			log.debug("main(args={}): removing → {}", args, removing);
            if (i / 39.0 < 0.5) {
                removing = myDeque.pollFirst();
            } else {
                removing = myDeque.pollLast();
            }

            System.out.println("Removing: " + removing);
        }

        System.out.println(myDeque);
        System.out.println(myDeque.size());
		log.debug("<<< Exiting main(args={})", args);
    }
}
