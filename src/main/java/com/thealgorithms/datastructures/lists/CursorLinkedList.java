package com.thealgorithms.datastructures.lists;

import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CursorLinkedList is an array-based implementation of a singly linked list.
 * Each node in the array simulates a linked list node, storing an element and
 * the index of the next node. This structure allows for efficient list operations
 * without relying on traditional pointers.
 *
 * @param <T> the type of elements in this list
 */
@SuppressWarnings({"rawtypes", "unchecked"})
public class CursorLinkedList<T> {
private static final Logger log = LoggerFactory.getLogger(CursorLinkedList.class);

    /**
     * Node represents an individual element in the list, containing the element
     * itself and a pointer (index) to the next node.
     */
    private static class Node<T> {
        T element;
        int next;

        Node(T element, int next) {
			log.debug(">>> Entering Node(element={},next={})", element, next);
            this.element = element;
			log.debug("Node(element={},next={}): this.element → {}", element, next, this.element);
            this.next = next;
			log.debug("<<< Exiting Node(element={},next={})", element, next);
        }
    }

    private final int os;
    private int head;
    private final Node<T>[] cursorSpace;
    private int count;
    private static final int CURSOR_SPACE_SIZE = 100;

    {
        // Initialize cursor space array and free list pointers
        cursorSpace = new Node[CURSOR_SPACE_SIZE];
        for (int i = 0; i < CURSOR_SPACE_SIZE; i++) {
            cursorSpace[i] = new Node<>(null, i + 1);
        }
        cursorSpace[CURSOR_SPACE_SIZE - 1].next = 0;
    }

    /**
     * Constructs an empty CursorLinkedList with the default capacity.
     */
    public CursorLinkedList() {
		log.debug(">>> Entering CursorLinkedList()");
        os = 0;
        count = 0;
        head = -1;
		log.debug("<<< Exiting CursorLinkedList()");
    }

    /**
     * Prints all elements in the list in their current order.
     */
    public void printList() {
		log.debug(">>> Entering printList()");
        if (head != -1) {
            int start = head;
            while (start != -1) {
                T element = cursorSpace[start].element;
                System.out.println(element.toString());
                start = cursorSpace[start].next;
            }
        }
		log.debug("<<< Exiting printList()");
    }

    /**
     * Finds the logical index of a specified element in the list.
     *
     * @param element the element to search for in the list
     * @return the logical index of the element, or -1 if not found
     * @throws NullPointerException if element is null
     */
    public int indexOf(T element) {
		log.debug(">>> Entering indexOf(element={})", element);
        if (element == null) {
			log.warn("Throwing NullPointerException from indexOf(element={})", element);
            throw new NullPointerException("Element cannot be null");
        }
        try {
            Objects.requireNonNull(element);
            Node<T> iterator = cursorSpace[head];
			log.debug("indexOf(element={}): iterator → {}", element, iterator);
            for (int i = 0; i < count; i++) {
                if (iterator.element.equals(element)) {
                    return i;
                }
                iterator = cursorSpace[iterator.next];
            }
        } catch (Exception e) {
			log.error("Exception in indexOf(element={}): {}", element, e.getMessage(), e);
		log.debug("<<< Exiting indexOf(element={})", element);
            return -1;
        }
        return -1;
    }

    /**
     * Retrieves an element at a specified logical index in the list.
     *
     * @param position the logical index of the element
     * @return the element at the specified position, or null if index is out of bounds
     */
    public T get(int position) {
		log.debug(">>> Entering get(position={})", position);
        if (position >= 0 && position < count) {
            int start = head;
            int counter = 0;
            while (start != -1) {
                T element = cursorSpace[start].element;
                if (counter == position) {
                    return element;
                }
                start = cursorSpace[start].next;
                counter++;
            }
        }
		log.debug("<<< Exiting get(position={})", position);
        return null;
    }

    /**
     * Removes the element at a specified logical index from the list.
     *
     * @param index the logical index of the element to remove
     */
    public void removeByIndex(int index) {
		log.debug(">>> Entering removeByIndex(index={})", index);
        if (index >= 0 && index < count) {
            T element = get(index);
			log.debug("removeByIndex(index={}): element → {}", index, element);
            remove(element);
        }
		log.debug("<<< Exiting removeByIndex(index={})", index);
    }

    /**
     * Removes a specified element from the list.
     *
     * @param element the element to be removed
     * @throws NullPointerException if element is null
     */
    public void remove(T element) {
		log.debug(">>> Entering remove(element={})", element);
        Objects.requireNonNull(element);
        T tempElement = cursorSpace[head].element;
        int tempNext = cursorSpace[head].next;
        if (tempElement.equals(element)) {
            free(head);
            head = tempNext;
			log.debug("remove(element={}): head → {}", element, head);
        } else {
            int prevIndex = head;
			log.debug("remove(element={}): prevIndex → {}", element, prevIndex);
            int currentIndex = cursorSpace[prevIndex].next;
			log.debug("remove(element={}): currentIndex → {}", element, currentIndex);
            while (currentIndex != -1) {
                T currentElement = cursorSpace[currentIndex].element;
                if (currentElement.equals(element)) {
                    cursorSpace[prevIndex].next = cursorSpace[currentIndex].next;
                    free(currentIndex);
                    break;
                }
                prevIndex = currentIndex;
                currentIndex = cursorSpace[prevIndex].next;
            }
        }
        count--;
		log.debug("<<< Exiting remove(element={})", element);
    }

    /**
     * Allocates a new node index for storing an element.
     *
     * @return the index of the newly allocated node
     * @throws OutOfMemoryError if no space is available in cursor space
     */
    private int alloc() {
		log.debug(">>> Entering alloc()");
        int availableNodeIndex = cursorSpace[os].next;
        if (availableNodeIndex == 0) {
			log.warn("Throwing OutOfMemoryError from alloc()");
            throw new OutOfMemoryError();
        }
        cursorSpace[os].next = cursorSpace[availableNodeIndex].next;
        cursorSpace[availableNodeIndex].next = -1;
		log.debug("<<< Exiting alloc()");
        return availableNodeIndex;
    }

    /**
     * Releases a node back to the free list.
     *
     * @param index the index of the node to release
     */
    private void free(int index) {
		log.debug(">>> Entering free(index={})", index);
        Node<T> osNode = cursorSpace[os];
        int osNext = osNode.next;
        cursorSpace[os].next = index;
        cursorSpace[index].element = null;
        cursorSpace[index].next = osNext;
		log.debug("<<< Exiting free(index={})", index);
    }

    /**
     * Appends an element to the end of the list.
     *
     * @param element the element to append
     * @throws NullPointerException if element is null
     */
    public void append(T element) {
		log.debug(">>> Entering append(element={})", element);
        Objects.requireNonNull(element);
        int availableIndex = alloc();
		log.debug("append(element={}): availableIndex → {}", element, availableIndex);
        cursorSpace[availableIndex].element = element;
        if (head == -1) {
            head = availableIndex;
			log.debug("append(element={}): head → {}", element, head);
        } else {
            int iterator = head;
			log.debug("append(element={}): iterator → {}", element, iterator);
            while (cursorSpace[iterator].next != -1) {
                iterator = cursorSpace[iterator].next;
            }
            cursorSpace[iterator].next = availableIndex;
        }
        cursorSpace[availableIndex].next = -1;
        count++;
		log.debug("<<< Exiting append(element={})", element);
    }
}
