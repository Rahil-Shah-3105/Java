package com.thealgorithms.datastructures.lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class is the nodes of the SinglyLinked List. They consist of a value and
 * a pointer to the node after them.
 */
class SinglyLinkedListNode {
private static final Logger log = LoggerFactory.getLogger(SinglyLinkedListNode.class);

    int value;
    SinglyLinkedListNode next = null;

    SinglyLinkedListNode() {
	log.debug(">>> Entering SinglyLinkedListNode()");
    }

    /**
     * Constructor
     *
     * @param value Value to be put in the node
     */
    SinglyLinkedListNode(int value) {
        this(value, null);
    }

    /**
     * Constructor
     *
     * @param value Value to be put in the node
     * @param next Reference to the next node
     */
    SinglyLinkedListNode(int value, SinglyLinkedListNode next) {
        this.value = value;
        this.next = next;
    }
}
