package com.thealgorithms.datastructures.lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class is a circular singly linked list implementation. In a circular linked list,
 * the last node points back to the first node, creating a circular chain.
 *
 * <p>This implementation includes basic operations such as appending elements
 * to the end, removing elements from a specified position, and converting
 * the list to a string representation.
 *
 * @param <E> the type of elements held in this list
 */
@SuppressWarnings("rawtypes")
public class CircleLinkedList<E> {
private static final Logger log = LoggerFactory.getLogger(CircleLinkedList.class);

    /**
     * A static nested class representing a node in the circular linked list.
     *
     * @param <E> the type of element stored in the node
     */
    static final class Node<E> {

        Node<E> next;
        E value;

        private Node(E value, Node<E> next) {
			log.debug(">>> Entering Node(value={},next={})", value, next);
            this.value = value;
			log.debug("Node(value={},next={}): this.value → {}", value, next, this.value);
            this.next = next;
			log.debug("<<< Exiting Node(value={},next={})", value, next);
        }
    }

    private int size;
    Node<E> head = null;
    private Node<E> tail;

    /**
     * Initializes a new circular linked list. A dummy head node is used for simplicity,
     * pointing initially to itself to ensure the list is never empty.
     */
    public CircleLinkedList() {
		log.debug(">>> Entering CircleLinkedList()");
        head = new Node<>(null, head);
		log.debug("CircleLinkedList(): head → {}", head);
        tail = head;
        size = 0;
		log.debug("<<< Exiting CircleLinkedList()");
    }

    /**
     * Returns the current size of the list.
     *
     * @return the number of elements in the list
     */
    public int getSize() {
		log.debug(">>> Entering getSize()");
		log.debug("<<< Exiting getSize()");
        return size;
    }

    /**
     * Appends a new element to the end of the list. Throws a NullPointerException if
     * a null value is provided.
     *
     * @param value the value to append to the list
     * @throws NullPointerException if the value is null
     */
    public void append(E value) {
		log.debug(">>> Entering append(value={})", value);
        if (value == null) {
			log.warn("Throwing NullPointerException from append(value={})", value);
            throw new NullPointerException("Cannot add null element to the list");
        }
        if (tail == null) {
            tail = new Node<>(value, head);
            head.next = tail;
			log.debug("append(value={}): tail → {}", value, tail);
        } else {
            tail.next = new Node<>(value, head);
            tail = tail.next;
        }
        size++;
		log.debug("<<< Exiting append(value={})", value);
    }

    /**
     * Returns a string representation of the list in the format "[ element1, element2, ... ]".
     * An empty list is represented as "[]".
     *
     * @return the string representation of the list
     */
    public String toString() {
		log.debug(">>> Entering toString()");
        if (size == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[ ");
		log.debug("toString(): sb → {}", sb);
        Node<E> current = head.next;
		log.debug("toString(): current → {}", current);
        while (current != head) {
            sb.append(current.value);
            if (current.next != head) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append(" ]");
		log.debug("<<< Exiting toString()");
        return sb.toString();
    }

    /**
     * Removes and returns the element at the specified position in the list.
     * Throws an IndexOutOfBoundsException if the position is invalid.
     *
     * @param pos the position of the element to remove
     * @return the value of the removed element
     * @throws IndexOutOfBoundsException if the position is out of range
     */
    public E remove(int pos) {
		log.debug(">>> Entering remove(pos={})", pos);
        if (pos >= size || pos < 0) {
			log.warn("Throwing IndexOutOfBoundsException from remove(pos={})", pos);
            throw new IndexOutOfBoundsException("Position out of bounds");
        }

        Node<E> before = head;
		log.debug("remove(pos={}): before → {}", pos, before);
        for (int i = 1; i <= pos; i++) {
            before = before.next;
        }
        Node<E> destroy = before.next;
		log.debug("remove(pos={}): destroy → {}", pos, destroy);
        E saved = destroy.value;
        before.next = destroy.next;
		log.debug("remove(pos={}): before.next → {}", pos, before.next);

        if (destroy == tail) {
            tail = before;
			log.debug("remove(pos={}): tail → {}", pos, tail);
        }
        destroy = null;
        size--;
		log.debug("<<< Exiting remove(pos={})", pos);
        return saved;
    }
}
