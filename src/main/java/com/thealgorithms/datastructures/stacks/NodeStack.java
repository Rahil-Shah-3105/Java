package com.thealgorithms.datastructures.stacks;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A stack implementation using linked nodes, supporting unlimited size without an ArrayList.
 *
 * <p>Each node in the stack contains data of generic type {@code Item}, along with references
 * to the next and previous nodes, supporting typical stack operations.
 *
 * <p>The stack follows a Last-In-First-Out (LIFO) order where elements added last are
 * removed first. Supported operations include push, pop, and peek.
 *
 * @param <Item> the type of elements held in this stack
 */
public class NodeStack<Item> {
private static final Logger log = LoggerFactory.getLogger(NodeStack.class);

    /**
     * Node class representing each element in the stack.
     */
    private class Node {
        Item data;
        Node previous;

        Node(Item data) {
			log.debug(">>> Entering Node(data={})", data);
            this.data = data;
			log.debug("Node(data={}): this.data → {}", data, this.data);
            this.previous = null;
			log.debug("<<< Exiting Node(data={})", data);
        }
    }

    private Node head; // Top node in the stack
    private int size; // Number of elements in the stack

    /**
     * Constructs an empty NodeStack.
     */
    public NodeStack() {
		log.debug(">>> Entering NodeStack()");
        head = null;
        size = 0;
		log.debug("<<< Exiting NodeStack()");
    }

    /**
     * Pushes an item onto the stack.
     *
     * @param item the item to be pushed onto the stack
     */
    public void push(Item item) {
		log.debug(">>> Entering push(item={})", item);
        Node newNode = new Node(item);
		log.debug("push(item={}): newNode → {}", item, newNode);
        newNode.previous = head;
		log.debug("push(item={}): newNode.previous → {}", item, newNode.previous);
        head = newNode;
		log.debug("push(item={}): head → {}", item, head);
        size++;
		log.debug("<<< Exiting push(item={})", item);
    }

    /**
     * Removes and returns the item at the top of the stack.
     *
     * @return the item at the top of the stack, or {@code null} if the stack is empty
     * @throws IllegalStateException if the stack is empty
     */
    public Item pop() {
		log.debug(">>> Entering pop()");
        if (isEmpty()) {
			log.warn("Throwing IllegalStateException from pop()");
            throw new IllegalStateException("Cannot pop from an empty stack.");
        }
        Item data = head.data;
		log.debug("pop(): data → {}", data);
        head = head.previous;
		log.debug("pop(): head → {}", head);
        size--;
		log.debug("<<< Exiting pop()");
        return data;
    }

    /**
     * Returns the item at the top of the stack without removing it.
     *
     * @return the item at the top of the stack, or {@code null} if the stack is empty
     * @throws IllegalStateException if the stack is empty
     */
    public Item peek() {
		log.debug(">>> Entering peek()");
        if (isEmpty()) {
			log.warn("Throwing IllegalStateException from peek()");
		log.debug("<<< Exiting peek()");
            throw new IllegalStateException("Cannot peek from an empty stack.");
        }
        return head.data;
    }

    /**
     * Checks whether the stack is empty.
     *
     * @return {@code true} if the stack has no elements, {@code false} otherwise
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return head == null;
    }

    /**
     * Returns the number of elements currently in the stack.
     *
     * @return the size of the stack
     */
    public int size() {
		log.debug(">>> Entering size()");
		log.debug("<<< Exiting size()");
        return size;
    }
}
