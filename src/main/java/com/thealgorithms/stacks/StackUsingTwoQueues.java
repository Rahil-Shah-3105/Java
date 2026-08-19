package com.thealgorithms.stacks;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A class that implements a stack using two queues.
 * This approach ensures that the stack's LIFO (Last In, First Out) behavior
 * is maintained by utilizing two queues for storage.
 * The mainQueue is used to store the elements of the stack, while the tempQueue
 * is used to temporarily store elements during the push operation.
 */
public class StackUsingTwoQueues {
private static final Logger log = LoggerFactory.getLogger(StackUsingTwoQueues.class);

    private Queue<Integer> mainQueue;
    private Queue<Integer> tempQueue;

    /**
     * Constructs an empty stack using two queues.
     */
    public StackUsingTwoQueues() {
		log.debug(">>> Entering StackUsingTwoQueues()");
        mainQueue = new LinkedList<>();
        tempQueue = new LinkedList<>();
		log.debug("<<< Exiting StackUsingTwoQueues()");
    }

    /**
     * Pushes an element onto the top of the stack.
     * The newly pushed element becomes the top of the stack.
     *
     * @param item The element to be pushed onto the stack.
     */
    public void push(int item) {
		log.debug(">>> Entering push(item={})", item);
        tempQueue.add(item);

        // Move all elements from the mainQueue to tempQueue to maintain LIFO order
        while (!mainQueue.isEmpty()) {
            tempQueue.add(mainQueue.remove());
        }

        // Swap the names of the two queues
        Queue<Integer> swap = mainQueue;
        mainQueue = tempQueue;
		log.debug("push(item={}): mainQueue → {}", item, mainQueue);
        tempQueue = swap; // tempQueue is now empty
		log.debug("<<< Exiting push(item={})", item);
    }

    /**
     * Removes and returns the element at the top of the stack.
     * Throws an exception if the stack is empty.
     *
     * @return The element at the top of the stack.
     * @throws NoSuchElementException if the stack is empty.
     */
    public int pop() {
		log.debug(">>> Entering pop()");
        if (mainQueue.isEmpty()) {
			log.warn("Throwing NoSuchElementException from pop()");
		log.debug("<<< Exiting pop()");
            throw new NoSuchElementException("Stack is empty");
        }
        return mainQueue.remove();
    }

    /**
     * Returns the element at the top of the stack without removing it.
     * Returns null if the stack is empty.
     *
     * @return The element at the top of the stack, or null if the stack is empty.
     */
    public Integer peek() {
		log.debug(">>> Entering peek()");
        if (mainQueue.isEmpty()) {
		log.debug("<<< Exiting peek()");
            return null;
        }
        return mainQueue.peek();
    }

    /**
     * Returns true if the stack is empty.
     *
     * @return true if the stack is empty; false otherwise.
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return mainQueue.isEmpty();
    }

    /**
     * Returns the number of elements in the stack.
     *
     * @return The size of the stack.
     */
    public int size() {
		log.debug(">>> Entering size()");
		log.debug("<<< Exiting size()");
        return mainQueue.size();
    }
}
