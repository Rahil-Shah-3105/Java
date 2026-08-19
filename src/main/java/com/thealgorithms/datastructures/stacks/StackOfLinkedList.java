package com.thealgorithms.datastructures.stacks;

import java.util.NoSuchElementException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A stack implementation using a singly linked list.
 *
 * <p>This class provides methods to push, pop, and peek elements in a Last-In-First-Out (LIFO) manner.
 * It keeps track of the number of elements in the stack and allows checking if the stack is empty.
 *
 * <p>This implementation does not allow null elements to be pushed onto the stack.
 */
final class StackOfLinkedList {
    private StackOfLinkedList() {
	log.debug(">>> Entering StackOfLinkedList()");
    }
}

// A node class for the linked list
class Node {
	private static final Logger log = LoggerFactory.getLogger(StackOfLinkedList.class);
    public int data;
    public Node next;

    Node(int data) {
		log.debug(">>> Entering Node(data={})", data);
        this.data = data;
		log.debug("Node(data={}): this.data → {}", data, this.data);
        this.next = null;
		log.debug("<<< Exiting Node(data={})", data);
    }
}

/**
 * A class that implements a stack using a linked list.
 *
 * <p>This stack supports basic operations:
 * <ul>
 * <li>push: Adds an element to the top of the stack</li>
 * <li>pop: Removes and returns the top element of the stack</li>
 * <li>peek: Returns the top element without removing it</li>
 * <li>isEmpty: Checks if the stack is empty</li>
 * <li>getSize: Returns the current size of the stack</li>
 * </ul>
 */
class LinkedListStack {

    private Node head; // Top of the stack
    private int size; // Number of elements in the stack

    /**
     * Initializes an empty stack.
     */
    LinkedListStack() {
		log.debug(">>> Entering LinkedListStack()");
        head = null;
        size = 0;
		log.debug("<<< Exiting LinkedListStack()");
    }

    /**
     * Adds an element to the top of the stack.
     *
     * @param x the element to be added
     * @return <tt>true</tt> if the element is added successfully
     */
    public boolean push(int x) {
		log.debug(">>> Entering push(x={})", x);
        Node newNode = new Node(x);
        newNode.next = head;
		log.debug("push(x={}): newNode.next → {}", x, newNode.next);
		log.debug("push(x={}): newNode → {}", x, newNode);
        head = newNode;
		log.debug("push(x={}): head → {}", x, head);
        size++;
		log.debug("<<< Exiting push(x={})", x);
        return true;
    }

    /**
     * Removes and returns the top element of the stack.
     *
     * @return the element at the top of the stack
     * @throws NoSuchElementException if the stack is empty
     */
    public int pop() {
		log.debug(">>> Entering pop()");
        if (size == 0) {
			log.warn("Throwing NoSuchElementException from pop()");
            throw new NoSuchElementException("Empty stack. Nothing to pop");
        }
        Node destroy = head;
		log.debug("pop(): destroy → {}", destroy);
        head = head.next;
		log.debug("pop(): head → {}", head);
        int retValue = destroy.data;
        destroy = null; // Help garbage collection
        size--;
		log.debug("<<< Exiting pop()");
        return retValue;
    }

    /**
     * Returns the top element of the stack without removing it.
     *
     * @return the element at the top of the stack
     * @throws NoSuchElementException if the stack is empty
     */
    public int peek() {
		log.debug(">>> Entering peek()");
        if (size == 0) {
			log.warn("Throwing NoSuchElementException from peek()");
		log.debug("<<< Exiting peek()");
            throw new NoSuchElementException("Empty stack. Nothing to peek");
        }
        return head.data;
    }

    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
        Node cur = head;
        StringBuilder builder = new StringBuilder();
		log.debug("toString(): builder → {}", builder);
		log.debug("toString(): cur → {}", cur);
        while (cur != null) {
            builder.append(cur.data).append("->");
            cur = cur.next;
        }
		log.debug("<<< Exiting toString()");
        return builder.replace(builder.length() - 2, builder.length(), "").toString(); // Remove the last "->"
    }

    /**
     * Checks if the stack is empty.
     *
     * @return <tt>true</tt> if the stack is empty, <tt>false</tt> otherwise
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return size == 0;
    }

    /**
     * Returns the current size of the stack.
     *
     * @return the number of elements in the stack
     */
    public int getSize() {
		log.debug(">>> Entering getSize()");
		log.debug("<<< Exiting getSize()");
        return size;
    }

    /**
     * Removes all elements from the stack.
     */
    public void makeEmpty() {
		log.debug(">>> Entering makeEmpty()");
        head = null;
        size = 0;
		log.debug("<<< Exiting makeEmpty()");
    }
}
