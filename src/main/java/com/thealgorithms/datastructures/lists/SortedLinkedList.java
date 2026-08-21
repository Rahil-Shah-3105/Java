package com.thealgorithms.datastructures.lists;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The SortedLinkedList class represents a singly linked list that maintains its elements in sorted order.
 * Elements are ordered based on their natural ordering, with smaller elements at the head and larger elements toward the tail.
 * The class provides methods for inserting, deleting, and searching elements, as well as checking if the list is empty.
 * <p>
 * This implementation utilizes a singly linked list to maintain a dynamically sorted list.
 * </p>
 * <p>
 * Further information can be found here:
 * https://runestone.academy/ns/books/published/cppds/LinearLinked/ImplementinganOrderedList.html
 * </p>
 *
 * <b>Usage Example:</b>
 * <pre>
 *     SortedLinkedList list = new SortedLinkedList();
 *     list.insert(10);
 *     list.insert(5);
 *     list.insert(20);
 *     System.out.println(list); // Outputs: [5, 10, 20]
 * </pre>
 */
public class SortedLinkedList {
	private static final Logger log = LoggerFactory.getLogger(SortedLinkedList.class);
    private Node head;
    private Node tail;

    /**
     * Initializes an empty sorted linked list.
     */
    public SortedLinkedList() {
		log.debug(">>> Entering SortedLinkedList()");
        this.head = null;
		log.debug("SortedLinkedList(): this.head → {}", this.head);
        this.tail = null;
		log.debug("<<< Exiting SortedLinkedList()");
    }

    /**
     * Inserts a new integer into the list, maintaining sorted order.
     *
     * @param value the integer to insert
     */
    public void insert(int value) {
		log.debug(">>> Entering insert(value={})", value);
        Node newNode = new Node(value);
        if (head == null) {
			log.debug("insert(value={}): newNode → {}", value, newNode);
			log.debug("insert(value={}): tail → {}", value, tail);
			log.debug("insert(value={}): this.tail → {}", value, this.tail);
			log.debug("insert(value={}): newNode.next → {}", value, newNode.next);
            this.head = newNode;
			log.debug("insert(value={}): head → {}", value, head);
			log.debug("insert(value={}): this.head → {}", value, this.head);
            this.tail = newNode;
        } else if (value < head.value) {
            newNode.next = this.head;
            this.head = newNode;
        } else if (value > tail.value) {
            this.tail.next = newNode;
            this.tail = newNode;
        } else {
            Node temp = head;
            while (temp.next != null && temp.next.value < value) {
                temp = temp.next;
            }
            newNode.next = temp.next;
            temp.next = newNode;
			log.debug("insert(value={}): temp.next → {}", value, temp.next);
            if (newNode.next == null) {
                this.tail = newNode;
            }
        }
		log.debug("<<< Exiting insert(value={})", value);
    }

    /**
     * Deletes the first occurrence of a specified integer in the list.
     *
     * @param value the integer to delete
     * @return {@code true} if the element was found and deleted; {@code false} otherwise
     */
    public boolean delete(int value) {
		log.debug(">>> Entering delete(value={})", value);
        if (this.head == null) {
            return false;
        } else if (this.head.value == value) {
            if (this.head.next == null) {
                this.head = null;
				log.debug("delete(value={}): head → {}", value, head);
				log.debug("delete(value={}): this.head → {}", value, this.head);
                this.tail = null;
            } else {
				log.debug("delete(value={}): tail → {}", value, tail);
				log.debug("delete(value={}): this.tail → {}", value, this.tail);
                this.head = this.head.next;
            }
            return true;
        } else {
            Node temp = this.head;
            while (temp.next != null) {
                if (temp.next.value == value) {
                    if (temp.next == this.tail) {
                        this.tail = temp;
                    }
                    temp.next = temp.next.next;
					log.debug("delete(value={}): temp.next → {}", value, temp.next);
                    return true;
                }
                temp = temp.next;
            }
			log.debug("<<< Exiting delete(value={})", value);
            return false;
        }
    }

    /**
     * Searches for a specified integer in the list.
     *
     * @param value the integer to search for
     * @return {@code true} if the value is present in the list; {@code false} otherwise
     */
    public boolean search(int value) {
		log.debug(">>> Entering search(value={})", value);
        Node temp = this.head;
        while (temp != null) {
            if (temp.value == value) {
                return true;
            }
            temp = temp.next;
        }
		log.debug("<<< Exiting search(value={})", value);
        return false;
    }

    /**
     * Checks if the list is empty.
     *
     * @return {@code true} if the list is empty; {@code false} otherwise
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return head == null;
    }

    /**
     * Returns a string representation of the sorted linked list in the format [element1, element2, ...].
     *
     * @return a string representation of the sorted linked list
     */
    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
        if (this.head != null) {
            List<String> elements = new ArrayList<>();
			log.debug("toString(): elements → {}", elements);
            Node temp = this.head;
            while (temp != null) {
                elements.add(String.valueOf(temp.value));
                temp = temp.next;
            }
            return "[" + String.join(", ", elements) + "]";
        } else {
			log.debug("<<< Exiting toString()");
            return "[]";
        }
    }

    /**
     * Node represents an element in the sorted linked list.
     */
    public final class Node {
        public final int value;
        public Node next;

        public Node(int value) {
			log.debug(">>> Entering Node(value={})", value);
            this.value = value;
			log.debug("Node(value={}): this.value → {}", value, this.value);
            this.next = null;
			log.debug("<<< Exiting Node(value={})", value);
        }
    }
}
