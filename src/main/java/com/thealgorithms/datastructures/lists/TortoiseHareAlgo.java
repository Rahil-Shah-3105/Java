package com.thealgorithms.datastructures.lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TortoiseHareAlgo<E> {
	private static final Logger log = LoggerFactory.getLogger(TortoiseHareAlgo.class);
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

    private Node<E> head = null;

    public TortoiseHareAlgo() {
		log.debug(">>> Entering TortoiseHareAlgo()");
        head = null;
		log.debug("<<< Exiting TortoiseHareAlgo()");
    }

    public void append(E value) {
		log.debug(">>> Entering append(value={})", value);
        Node<E> newNode = new Node<>(value, null);
        if (head == null) {
			log.debug("append(value={}): newNode → {}", value, newNode);
            head = newNode;
			log.debug("append(value={}): head → {}", value, head);
            return;
        }
        Node<E> current = head;
		log.debug("append(value={}): current → {}", value, current);
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
		log.debug("append(value={}): current.next → {}", value, current.next);
		log.debug("<<< Exiting append(value={})", value);
    }

    public E getMiddle() {
		log.debug(">>> Entering getMiddle()");
        if (head == null) {
            return null;
        }

        Node<E> slow = head;
		log.debug("getMiddle(): slow → {}", slow);
        Node<E> fast = head;
		log.debug("getMiddle(): fast → {}", fast);

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

		log.debug("<<< Exiting getMiddle()");
        return slow.value;
    }

    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
        StringBuilder sb = new StringBuilder("[");
        Node<E> current = head;
		log.debug("toString(): current → {}", current);
		log.debug("toString(): sb → {}", sb);
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
		log.debug("<<< Exiting toString()");
        return sb.toString();
    }
}
