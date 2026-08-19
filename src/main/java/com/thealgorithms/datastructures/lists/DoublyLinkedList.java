package com.thealgorithms.datastructures.lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class implements a DoublyLinkedList. This is done using the classes
 * LinkedList and Link.
 *
 * <p>
 * A linked list is similar to an array, it holds values. However, links in a
 * linked list do not have indexes. With a linked list you do not need to
 * predetermine it's size as it grows and shrinks as it is edited. This is an
 * example of a double ended, doubly linked list. Each link references the next
 * link and the previous one.
 *
 * @author Unknown
 */
public final class DoublyLinkedList {

    /**
     * Head refers to the front of the list
     */
    protected Link head;
    /**
     * Tail refers to the back of the list
     */
    private Link tail;
    /**
     * Link Operations to perform operations on nodes of the list
     */
    private LinkOperations linkOperations;

    /**
     * Default Constructor
     */
    public DoublyLinkedList() {
		log.debug(">>> Entering DoublyLinkedList()");
        head = null;
		log.debug("DoublyLinkedList(): head → {}", head);
        tail = null;
    }

    /**
     * Constructs a list containing the elements of the array
     *
     * @param array the array whose elements are to be placed into this list
     * @throws NullPointerException if the specified collection is null
     */
    public DoublyLinkedList(int[] array) {
        if (array == null) {
            throw new NullPointerException();
        }
        for (int i : array) {
            linkOperations.insertTail(i, this);
        }
    }

    /**
     * Returns true if list is empty
     *
     * @return true if list is empty
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return (head == null);
    }

    /**
     * Prints contents of the list
     */
    public void display() { // Prints contents of the list
        Link current = head;
        while (current != null) {
			log.debug(">>> Entering display()");
            current.displayLink();
            current = current.next;
        }
        System.out.println();
    }

    /**
     * Prints the contents of the list in reverse order
     */
    public void displayBackwards() {
		log.debug(">>> Entering displayBackwards()");
        Link current = tail;
        while (current != null) {
			log.debug("displayBackwards(): current → {}", current);
            current.displayLink();
            current = current.previous;
        }
        System.out.println();
		log.debug("<<< Exiting displayBackwards()");
    }
}

/**
 * This class is used to implement the nodes of the linked list.
 *
 * @author Unknown
 */
class Link {
private static final Logger log = LoggerFactory.getLogger(DoublyLinkedList.class);

    /**
     * Value of node
     */
    public int value;
    /**
     * This points to the link in front of the new link
     */
    public Link next;
    /**
     * This points to the link behind the new link
     */
    public Link previous;

    /**
     * Constructor
     *
     * @param value Value of node
     */
    Link(int value) {
		log.debug(">>> Entering Link(value={})", value);
        this.value = value;
		log.debug("<<< Exiting Link(value={})", value);
    }

    /**
     * Displays the node
     */
    public void displayLink() {
		log.debug(">>> Entering displayLink()");
        System.out.print(value + " ");
		log.debug("<<< Exiting displayLink()");
    }

    /**
     * Main Method
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        DoublyLinkedList myList = new DoublyLinkedList();
        LinkOperations linkOperations = new LinkOperations();
		log.debug("main(args={}): linkOperations → {}", args, linkOperations);
		log.debug("main(args={}): myList → {}", args, myList);
        linkOperations.insertHead(13, myList);
        linkOperations.insertHead(7, myList);
        linkOperations.insertHead(10, myList);
        myList.display(); // <-- 10(head) <--> 7 <--> 13(tail) -->
        myList.displayBackwards();

        linkOperations.insertTail(11, myList);
        myList.display(); // <-- 10(head) <--> 7 <--> 13 <--> 11(tail) -->
        myList.displayBackwards();

        linkOperations.deleteTail();
        myList.display(); // <-- 10(head) <--> 7 <--> 13(tail) -->
        myList.displayBackwards();

        linkOperations.delete(7);
        myList.display(); // <-- 10(head) <--> 13(tail) -->
        myList.displayBackwards();

        linkOperations.insertOrdered(23, myList);
        linkOperations.insertOrdered(67, myList);
        linkOperations.insertOrdered(3, myList);
        myList.display(); // <-- 3(head) <--> 10 <--> 13 <--> 23 <--> 67(tail) -->
        linkOperations.insertElementByIndex(5, 1, myList);
        myList.display(); // <-- 3(head) <--> 5 <--> 10 <--> 13 <--> 23 <--> 67(tail) -->
        myList.displayBackwards();
        linkOperations.reverse(); // <-- 67(head) <--> 23 <--> 13 <--> 10 <--> 5 <--> 3(tail) -->
        myList.display();

        linkOperations.clearList();
        myList.display();
        myList.displayBackwards();
        linkOperations.insertHead(20, myList);
        myList.display();
        myList.displayBackwards();
		log.debug("<<< Exiting main(args={})", args);
    }
}

/*
 * This class implements the operations of the Link nodes.
 */
class LinkOperations {

    /**
     * Head refers to the front of the list
     */
    private Link head;
    /**
     * Tail refers to the back of the list
     */
    private Link tail;

    /**
     * Size refers to the number of elements present in the list
     */
    private int size;

    /**
     * Insert an element at the head
     *
     * @param x Element to be inserted
     */
    public void insertHead(int x, DoublyLinkedList doublyLinkedList) {
		log.debug(">>> Entering insertHead(x={},doublyLinkedList={})", x, doublyLinkedList);
        Link newLink = new Link(x); // Create a new link with a value attached to it
        if (doublyLinkedList.isEmpty()) { // Set the first element added to be the tail
			log.debug("insertHead(x={},doublyLinkedList={}): newLink → {}", x, doublyLinkedList, newLink);
            tail = newLink;
			log.debug("insertHead(x={},doublyLinkedList={}): tail → {}", x, doublyLinkedList, tail);
        } else {
            head.previous = newLink; // newLink <-- currenthead(head)
        }
        newLink.next = head; // newLink <--> currenthead(head)
        head = newLink; // newLink(head) <--> oldhead
        ++size;
		log.debug("<<< Exiting insertHead(x={},doublyLinkedList={})", x, doublyLinkedList);
    }

    /**
     * Insert an element at the tail
     *
     * @param x Element to be inserted
     */
    public void insertTail(int x, DoublyLinkedList doublyLinkedList) {
		log.debug(">>> Entering insertTail(x={},doublyLinkedList={})", x, doublyLinkedList);
        Link newLink = new Link(x);
        newLink.next = null; // currentTail(tail)     newlink -->
        if (doublyLinkedList.isEmpty()) { // Check if there are no elements in list then it adds first element
		log.debug("insertTail(x={},doublyLinkedList={}): newLink → {}", x, doublyLinkedList, newLink);
            tail = newLink;
            head = tail;
			log.debug("insertTail(x={},doublyLinkedList={}): tail → {}", x, doublyLinkedList, tail);
			log.debug("insertTail(x={},doublyLinkedList={}): head → {}", x, doublyLinkedList, head);
        } else {
            tail.next = newLink; // currentTail(tail) --> newLink -->
            newLink.previous = tail; // currentTail(tail) <--> newLink -->
            tail = newLink; // oldTail <--> newLink(tail) -->
        }
        ++size;
		log.debug("<<< Exiting insertTail(x={},doublyLinkedList={})", x, doublyLinkedList);
    }

    /**
     * Insert an element at the index
     *
     * @param x Element to be inserted
     * @param index Index(from start) at which the element x to be inserted
     */
    public void insertElementByIndex(int x, int index, DoublyLinkedList doublyLinkedList) {
		log.debug(">>> Entering insertElementByIndex(x={},index={},doublyLinkedList={})", x, index, doublyLinkedList);
        if (index > size) {
			log.warn("Throwing IndexOutOfBoundsException from insertElementByIndex(x={},index={},doublyLinkedList={})", x, index, doublyLinkedList);
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (index == 0) {
            insertHead(x, doublyLinkedList);
        } else {
            if (index == size) {
                insertTail(x, doublyLinkedList);
            } else {
                Link newLink = new Link(x);
				log.debug("insertElementByIndex(x={},index={},doublyLinkedList={}): newLink → {}", x, index, doublyLinkedList, newLink);
                Link previousLink = head; //
                for (int i = 1; i < index; i++) { // Loop to reach the index
                    previousLink = previousLink.next;
				log.debug("insertElementByIndex(x={},index={},doublyLinkedList={}): previousLink → {}", x, index, doublyLinkedList, previousLink);
                }
                // previousLink is the Link at index - 1 from start
                previousLink.next.previous = newLink;
                newLink.next = previousLink.next;
				log.debug("insertElementByIndex(x={},index={},doublyLinkedList={}): newLink.next → {}", x, index, doublyLinkedList, newLink.next);
				log.debug("insertElementByIndex(x={},index={},doublyLinkedList={}): previousLink.next → {}", x, index, doublyLinkedList, previousLink.next);
                newLink.previous = previousLink;
				log.debug("insertElementByIndex(x={},index={},doublyLinkedList={}): newLink.previous → {}", x, index, doublyLinkedList, newLink.previous);
                previousLink.next = newLink;
            }
        }
        ++size;
		log.debug("<<< Exiting insertElementByIndex(x={},index={},doublyLinkedList={})", x, index, doublyLinkedList);
    }

    /**
     * Delete the element at the head
     *
     * @return The new head
     */
    public Link deleteHead() {
		log.debug(">>> Entering deleteHead()");
        Link temp = head;
        head = head.next; // oldHead <--> 2ndElement(head)

        if (head == null) {
            tail = null;
			log.debug("deleteHead(): tail → {}", tail);
        } else {
            head.previous = null; // oldHead --> 2ndElement(head) nothing pointing at old head so
                                  // will be removed
        }
        --size;
		log.debug("<<< Exiting deleteHead()");
        return temp;
    }

    /**
     * Delete the element at the tail
     *
     * @return The new tail
     */
    public Link deleteTail() {
		log.debug(">>> Entering deleteTail()");
        Link temp = tail;
        tail = tail.previous; // 2ndLast(tail) <--> oldTail --> null

        if (tail == null) {
            head = null;
			log.debug("deleteTail(): head → {}", head);
        } else {
            tail.next = null; // 2ndLast(tail) --> null
        }
        --size;
		log.debug("<<< Exiting deleteTail()");
        return temp;
    }

    /**
     * Delete the element from somewhere in the list
     *
     * @param x element to be deleted
     * @return Link deleted
     */
    public void delete(int x) {
		log.debug(">>> Entering delete(x={})", x);
        Link current = head;

		log.debug("delete(x={}): current → {}", x, current);
        while (current.value != x) { // Find the position to delete
            if (current != tail) {
                current = current.next;
            } else { // If we reach the tail and the element is still not found
				log.warn("Throwing RuntimeException from delete(x={})", x);
                throw new RuntimeException("The element to be deleted does not exist!");
            }
        }

        if (current == head) {
            deleteHead();
        } else if (current == tail) {
            deleteTail();
        } else { // Before: 1 <--> 2(current) <--> 3
            current.previous.next = current.next; // 1 --> 3
            current.next.previous = current.previous; // 1 <--> 3
        }
        --size;
		log.debug("<<< Exiting delete(x={})", x);
    }

    /**
     * Inserts element and reorders
     *
     * @param x Element to be added
     */
    public void insertOrdered(int x, DoublyLinkedList doublyLinkedList) {
		log.debug(">>> Entering insertOrdered(x={},doublyLinkedList={})", x, doublyLinkedList);
        Link newLink = new Link(x);
        Link current = head;
		log.debug("insertOrdered(x={},doublyLinkedList={}): current → {}", x, doublyLinkedList, current);
		log.debug("insertOrdered(x={},doublyLinkedList={}): newLink → {}", x, doublyLinkedList, newLink);
        while (current != null && x > current.value) { // Find the position to insert
            current = current.next;
        }

        if (current == head) {
            insertHead(x, doublyLinkedList);
        } else if (current == null) {
            insertTail(x, doublyLinkedList);
        } else { // Before: 1 <--> 2(current) <--> 3
            newLink.previous = current.previous; // 1 <-- newLink
			log.debug("insertOrdered(x={},doublyLinkedList={}): newLink.previous → {}", x, doublyLinkedList, newLink.previous);
            current.previous.next = newLink; // 1 <--> newLink
            newLink.next = current; // 1 <--> newLink --> 2(current) <--> 3
            current.previous = newLink; // 1 <--> newLink <--> 2(current) <--> 3
        }
        ++size;
		log.debug("<<< Exiting insertOrdered(x={},doublyLinkedList={})", x, doublyLinkedList);
    }

    /**
     * Deletes the passed node from the current list
     *
     * @param z Element to be deleted
     */
    public void deleteNode(Link z) {
		log.debug(">>> Entering deleteNode(z={})", z);
        if (z.next == null) {
            deleteTail();
        } else if (z == head) {
            deleteHead();
        } else { // before <-- 1 <--> 2(z) <--> 3 -->
            z.previous.next = z.next; // 1 --> 3
            z.next.previous = z.previous; // 1 <--> 3
        }
        --size;
		log.debug("<<< Exiting deleteNode(z={})", z);
    }

    public void removeDuplicates(DoublyLinkedList l) {
		log.debug(">>> Entering removeDuplicates(l={})", l);
        Link linkOne = l.head;
        while (linkOne.next != null) { // list is present
			log.debug("removeDuplicates(l={}): linkOne → {}", l, linkOne);
            Link linkTwo = linkOne.next; // second link for comparison
			log.debug("removeDuplicates(l={}): linkTwo → {}", l, linkTwo);
            while (linkTwo.next != null) {
                if (linkOne.value == linkTwo.value) { // if there are duplicates values then
                    delete(linkTwo.value); // delete the link
                }
                linkTwo = linkTwo.next; // go to next link
            }
            linkOne = linkOne.next; // go to link link to iterate the whole list again
        }
		log.debug("<<< Exiting removeDuplicates(l={})", l);
    }

    /**
     * Reverses the list in place
     */
    public void reverse() {
		log.debug(">>> Entering reverse()");
        // Keep references to the head and tail
        Link thisHead = this.head;
        Link thisTail = this.tail;

        // Flip the head and tail references
        this.head = thisTail;
        this.tail = thisHead;
		log.debug("reverse(): this.head → {}", this.head);

        // While the link we're visiting is not null, flip the
		log.debug("reverse(): this.tail → {}", this.tail);
        // next and previous links
        Link nextLink = thisHead;
		log.debug("reverse(): nextLink → {}", nextLink);
        while (nextLink != null) {
            Link nextLinkNext = nextLink.next;
            Link nextLinkPrevious = nextLink.previous;
            nextLink.next = nextLinkPrevious;
			log.debug("reverse(): nextLink.next → {}", nextLink.next);
            nextLink.previous = nextLinkNext;
			log.debug("reverse(): nextLink.previous → {}", nextLink.previous);

            // Now, we want to go to the next link
            nextLink = nextLinkNext;
        }
		log.debug("<<< Exiting reverse()");
    }

    /**
     * Clears List
     */
    public void clearList() {
		log.debug(">>> Entering clearList()");
		log.debug("clearList(): tail → {}", tail);
        head = null;
        tail = null;
        size = 0;
		log.debug("<<< Exiting clearList()");
    }
}
