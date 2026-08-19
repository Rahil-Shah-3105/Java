package com.thealgorithms.stacks;

import java.util.EmptyStackException;
import java.util.Stack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Min-Stack implementation using a single stack.
 *
 * This stack supports push, pop, and retrieving the minimum element
 * in constant time (O(1)) using a modified approach where the stack
 * stores both the element and the minimum value so far.
 *
 * @author Hardvan
 */
public class MinStackUsingSingleStack {
	private static final Logger log = LoggerFactory.getLogger(MinStackUsingSingleStack.class);
    private final Stack<long[]> stack = new Stack<>();

    /**
     * Pushes a new value onto the stack.
     * Each entry stores both the value and the minimum value so far.
     *
     * @param value The value to be pushed onto the stack.
     */
    public void push(int value) {
		log.debug(">>> Entering push(value={})", value);
        if (stack.isEmpty()) {
            stack.push(new long[] {value, value});
        } else {
            long minSoFar = Math.min(value, stack.peek()[1]);
			log.debug("push(value={}): minSoFar → {}", value, minSoFar);
            stack.push(new long[] {value, minSoFar});
        }
		log.debug("<<< Exiting push(value={})", value);
    }

    /**
     * Removes the top element from the stack.
     */
    public void pop() {
		log.debug(">>> Entering pop()");
        if (!stack.isEmpty()) {
            stack.pop();
        }
		log.debug("<<< Exiting pop()");
    }

    /**
     * Retrieves the top element from the stack.
     *
     * @return The top element of the stack.
     */
    public int top() {
		log.debug(">>> Entering top()");
        if (!stack.isEmpty()) {
			log.debug("<<< Exiting top()");
            return (int) stack.peek()[0];
        }
        throw new EmptyStackException();
    }

    /**
     * Retrieves the minimum element in the stack.
     *
     * @return The minimum element so far.
     */
    public int getMin() {
		log.debug(">>> Entering getMin()");
        if (!stack.isEmpty()) {
			log.debug("<<< Exiting getMin()");
            return (int) stack.peek()[1];
        }
        throw new EmptyStackException();
    }
}
