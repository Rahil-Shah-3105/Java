package com.thealgorithms.datastructures.lists;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.StringJoiner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <a href="https://en.wikipedia.org/wiki/Linked_list">wikipedia</a>
 */
public class SinglyLinkedList implements Iterable<Integer> {
private static final Logger log = LoggerFactory.getLogger(SinglyLinkedList.class);

    /**
     * Head refer to the front of the list
     */
    private SinglyLinkedListNode head;

    /**
     * Size of SinglyLinkedList
     */
    private int size;

    /**
     * Init SinglyLinkedList
     */
    public SinglyLinkedList() {
		log.debug(">>> Entering SinglyLinkedList()");
        head = null;
        size = 0;
		log.debug("<<< Exiting SinglyLinkedList()");
    }

    /**
     * Init SinglyLinkedList with specified head node and size
     *
     * @param head the head node of list
     * @param size the size of list
     */
    public SinglyLinkedList(SinglyLinkedListNode head, int size) {
        this.head = head;
        this.size = size;
    }

    /**
     * Detects if there is a loop in the singly linked list using floy'd turtle
     * and hare algorithm.
     *
     */
    public boolean detectLoop() {
		log.debug(">>> Entering detectLoop()");
        SinglyLinkedListNode currentNodeFast = head;
        SinglyLinkedListNode currentNodeSlow = head;
		log.debug("detectLoop(): currentNodeSlow → {}", currentNodeSlow);
		log.debug("detectLoop(): currentNodeFast → {}", currentNodeFast);
        while (currentNodeFast != null && currentNodeFast.next != null) {
            currentNodeFast = currentNodeFast.next.next;
            currentNodeSlow = currentNodeSlow.next;
            if (currentNodeFast == currentNodeSlow) {
                return true;
            }
        }
		log.debug("<<< Exiting detectLoop()");
        return false;
    }

    /**
     * Return the node in the middle of the list
     * If the length of the list is even then return item number length/2
     * @return middle node of the list
     */
    public SinglyLinkedListNode middle() {
		log.debug(">>> Entering middle()");
        if (head == null) {
            return null;
        }
        SinglyLinkedListNode firstCounter = head;
		log.debug("middle(): firstCounter → {}", firstCounter);
        SinglyLinkedListNode secondCounter = firstCounter.next;
		log.debug("middle(): secondCounter → {}", secondCounter);
        while (secondCounter != null && secondCounter.next != null) {
            firstCounter = firstCounter.next;
            secondCounter = secondCounter.next.next;
        }
		log.debug("<<< Exiting middle()");
        return firstCounter;
    }

    /**
     * Swaps nodes of two given values a and b.
     *
     */
    public void swapNodes(int valueFirst, int valueSecond) {
		log.debug(">>> Entering swapNodes(valueFirst={},valueSecond={})", valueFirst, valueSecond);
        if (valueFirst == valueSecond) {
            return;
        }
        SinglyLinkedListNode previousA = null;
		log.debug("swapNodes(valueFirst={},valueSecond={}): previousA → {}", valueFirst, valueSecond, previousA);
        SinglyLinkedListNode currentA = head;
		log.debug("swapNodes(valueFirst={},valueSecond={}): currentA → {}", valueFirst, valueSecond, currentA);
        while (currentA != null && currentA.value != valueFirst) {
            previousA = currentA;
            currentA = currentA.next;
        }

        SinglyLinkedListNode previousB = null;
		log.debug("swapNodes(valueFirst={},valueSecond={}): previousB → {}", valueFirst, valueSecond, previousB);
        SinglyLinkedListNode currentB = head;
		log.debug("swapNodes(valueFirst={},valueSecond={}): currentB → {}", valueFirst, valueSecond, currentB);
        while (currentB != null && currentB.value != valueSecond) {
            previousB = currentB;
            currentB = currentB.next;
        }
        /* If either of 'a' or 'b' is not present, then return */
        if (currentA == null || currentB == null) {
            return;
        }

        // If 'a' is not head node of list
        if (previousA != null) {
            previousA.next = currentB;
			log.debug("swapNodes(valueFirst={},valueSecond={}): previousA.next → {}", valueFirst, valueSecond, previousA.next);
        } else {
            // make 'b' as the new head
            head = currentB;
        }

        // If 'b' is not head node of list
        if (previousB != null) {
            previousB.next = currentA;
			log.debug("swapNodes(valueFirst={},valueSecond={}): previousB.next → {}", valueFirst, valueSecond, previousB.next);
        } else {
            // Make 'a' as new head
            head = currentA;
        }
        // Swap next pointer

        var temp = currentA.next;
		log.debug("swapNodes(valueFirst={},valueSecond={}): currentB.next → {}", valueFirst, valueSecond, currentB.next);
        currentA.next = currentB.next;
		log.debug("swapNodes(valueFirst={},valueSecond={}): currentA.next → {}", valueFirst, valueSecond, currentA.next);
        currentB.next = temp;
		log.debug("<<< Exiting swapNodes(valueFirst={},valueSecond={})", valueFirst, valueSecond);
    }

    /**
     * Reverse a singly linked list[Iterative] from a given node till the end
     *
     */
    public SinglyLinkedListNode reverseListIter(SinglyLinkedListNode node) {
		log.debug(">>> Entering reverseListIter(node={})", node);
        SinglyLinkedListNode prev = null;
        SinglyLinkedListNode curr = node;
		log.debug("reverseListIter(node={}): curr → {}", node, curr);
		log.debug("reverseListIter(node={}): prev → {}", node, prev);

        while (curr != null && curr.next != null) {
            var next = curr.next;
            curr.next = prev;
			log.debug("reverseListIter(node={}): curr.next → {}", node, curr.next);
            prev = curr;
            curr = next;
        }
        // when curr.next==null, the current element is left without pointing it to its prev,so
        if (curr != null) {
            curr.next = prev;
            prev = curr;
			log.debug(">>> Entering next()");
			log.warn("Throwing NoSuchElementException from next()");
			log.debug("<<< Exiting next()");
        }
        // prev will be pointing to the last element in the Linkedlist, it will be the new head of
        // the reversed linkedlist
		log.debug("<<< Exiting reverseListIter(node={})", node);
        return prev;
    }
    /**
     * Reverse a singly linked list[Recursive] from a given node till the end
     *
     */
    public SinglyLinkedListNode reverseListRec(SinglyLinkedListNode head) {
		log.debug(">>> Entering reverseListRec(head={})", head);
        if (head == null || head.next == null) {
            return head;
        }

        SinglyLinkedListNode prev = null;
        SinglyLinkedListNode h2 = reverseListRec(head.next);
		log.debug("reverseListRec(head={}): h2 → {}", head, h2);

        head.next.next = head;
        head.next = prev;
		log.debug("reverseListRec(head={}): head.next → {}", head, head.next);

		log.debug("<<< Exiting reverseListRec(head={})", head);
        return h2;
    }

    /**
     * Clear all nodes in the list
     */
    public void clear() {
		log.debug(">>> Entering clear()");
        SinglyLinkedListNode cur = head;
        while (cur != null) {
            cur = cur.next;
			log.debug("clear(): cur → {}", cur);
        }
        head = null;
		log.debug("clear(): head → {}", head);
        size = 0;
		log.debug("<<< Exiting clear()");
    }

    /**
     * Checks if the list is empty
     *
     * @return {@code true} if list is empty, otherwise {@code false}.
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return size == 0;
    }

    /**
     * Returns the size of the linked list.
     *
     * @return the size of the list.
     */
    public int size() {
		log.debug(">>> Entering size()");
		log.debug("<<< Exiting size()");
        return size;
    }

    /**
     * Get head of the list.
     *
     * @return head of the list.
     */
    public SinglyLinkedListNode getHead() {
		log.debug(">>> Entering getHead()");
		log.debug("<<< Exiting getHead()");
        return head;
    }

    /**
     * Set head of the list.
     *
     */
    public void setHead(SinglyLinkedListNode head) {
		log.debug(">>> Entering setHead(head={})", head);
        this.head = head;
		log.debug("<<< Exiting setHead(head={})", head);
    }

    /**
     * Calculate the count of the list manually
     *
     * @return count of the list
     */
    public int count() {
		log.debug(">>> Entering count()");
        int count = 0;
        for (final var element : this) {
            ++count;
			log.debug("count(): count → {}", count);
        }
		log.debug("<<< Exiting count()");
        return count;
    }

    /**
     * Test if the value key is present in the list.
     *
     * @param key the value to be searched.
     * @return {@code true} if key is present in the list, otherwise
     * {@code false}.
     */
    public boolean search(final int key) {
		log.debug(">>> Entering search(key={})", key);
        for (final var element : this) {
            if (element == key) {
                return true;
            }
        }
		log.debug("<<< Exiting search(key={})", key);
        return false;
    }

    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
        StringJoiner joiner = new StringJoiner("->");
        for (final var element : this) {
			log.debug("toString(): joiner → {}", joiner);
            joiner.add(element + "");
        }
		log.debug("<<< Exiting toString()");
        return joiner.toString();
    }

    public void deleteDuplicates() {
		log.debug(">>> Entering deleteDuplicates()");
        SinglyLinkedListNode pred = head;
        // predecessor = the node
		log.debug("deleteDuplicates(): pred → {}", pred);
        // having sublist of its duplicates
        SinglyLinkedListNode newHead = head;
		log.debug("deleteDuplicates(): newHead → {}", newHead);
        while (newHead != null) {
            // if it's a beginning of duplicates sublist
            // skip all duplicates
            if (newHead.next != null && newHead.value == newHead.next.value) {
                // move till the end of duplicates sublist
                while (newHead.next != null && newHead.value == newHead.next.value) {
                    newHead = newHead.next;
                }
                // skip all duplicates
                pred.next = newHead.next;
				log.debug("deleteDuplicates(): pred.next → {}", pred.next);
                newHead = null;
                // otherwise, move predecessor
            }
            // move forward
            pred = pred.next;
            newHead = pred;
        }
		log.debug("<<< Exiting deleteDuplicates()");
    }

    public void print() {
		log.debug(">>> Entering print()");
        SinglyLinkedListNode temp = head;
        while (temp != null && temp.next != null) {
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        if (temp != null) {
            System.out.print(temp.value);
            System.out.println();
        }
		log.debug("<<< Exiting print()");
    }

    /**
     * Inserts an element at the head of the list
     *
     * @param x element to be added
     */
    public void insertHead(int x) {
		log.debug(">>> Entering insertHead(x={})", x);
        insertNth(x, 0);
		log.debug("<<< Exiting insertHead(x={})", x);
    }

    /**
     * Insert an element at the tail of the list
     *
     * @param data element to be added
     */
    public void insert(int data) {
		log.debug(">>> Entering insert(data={})", data);
        insertNth(data, size);
		log.debug("<<< Exiting insert(data={})", data);
    }

    /**
     * Inserts a new node at a specified position of the list
     *
     * @param data data to be stored in a new node
     * @param position position at which a new node is to be inserted
     */
    public void insertNth(int data, int position) {
		log.debug(">>> Entering insertNth(data={},position={})", data, position);
        checkBounds(position, 0, size);
        SinglyLinkedListNode newNode = new SinglyLinkedListNode(data);
		log.debug("insertNth(data={},position={}): newNode → {}", data, position, newNode);
        if (head == null) {
            /* the list is empty */
            head = newNode;
            size++;
			log.debug("insertNth(data={},position={}): head → {}", data, position, head);
            return;
        }
        if (position == 0) {
            /* insert at the head of the list */
            newNode.next = head;
			log.debug("insertNth(data={},position={}): newNode.next → {}", data, position, newNode.next);
            head = newNode;
            size++;
            return;
        }

        SinglyLinkedListNode cur = head;
		log.debug("insertNth(data={},position={}): cur → {}", data, position, cur);
        for (int i = 0; i < position - 1; ++i) {
            cur = cur.next;
        }
        newNode.next = cur.next;
        cur.next = newNode;
		log.debug("insertNth(data={},position={}): cur.next → {}", data, position, cur.next);
        size++;
		log.debug("<<< Exiting insertNth(data={},position={})", data, position);
    }

    /**
     * Deletes a node at the head
     */
    public void deleteHead() {
		log.debug(">>> Entering deleteHead()");
        deleteNth(0);
		log.debug("<<< Exiting deleteHead()");
    }

    /**
     * Deletes an element at the tail
     */
    public void delete() {
		log.debug(">>> Entering delete()");
        deleteNth(size - 1);
		log.debug("<<< Exiting delete()");
    }

    /**
     * Deletes an element at Nth position
     */
    public void deleteNth(int position) {
		log.debug(">>> Entering deleteNth(position={})", position);
        checkBounds(position, 0, size - 1);
        if (position == 0) {
            head = head.next;
			log.debug("deleteNth(position={}): head → {}", position, head);
            /* clear to let GC do its work */
            size--;
            return;
        }
        SinglyLinkedListNode cur = head;
		log.debug("deleteNth(position={}): cur → {}", position, cur);
        for (int i = 0; i < position - 1; ++i) {
            cur = cur.next;
        }

        cur.next = cur.next.next;
		log.debug("deleteNth(position={}): cur.next → {}", position, cur.next);
        size--;
		log.debug("<<< Exiting deleteNth(position={})", position);
    }

    /**
     * Return element at special index.
     *
     * @param index given index of element
     * @return element at special index.
     */
    public int getNth(int index) {
		log.debug(">>> Entering getNth(index={})", index);
        checkBounds(index, 0, size - 1);
        SinglyLinkedListNode cur = head;
		log.debug("getNth(index={}): cur → {}", index, cur);
        for (int i = 0; i < index; ++i) {
            cur = cur.next;
        }
		log.debug("<<< Exiting getNth(index={})", index);
        return cur.value;
    }

    /**
     * @param position to check position
     * @param low low index
     * @param high high index
     * @throws IndexOutOfBoundsException if {@code position} not in range
     * {@code low} to {@code high}
     */
    public void checkBounds(int position, int low, int high) {
		log.debug(">>> Entering checkBounds(position={},low={},high={})", position, low, high);
        if (position > high || position < low) {
			log.warn("Throwing IndexOutOfBoundsException from checkBounds(position={},low={},high={})", position, low, high);
		log.debug("<<< Exiting checkBounds(position={},low={},high={})", position, low, high);
            throw new IndexOutOfBoundsException(position + "");
        }
    }

    /**
     * Driver Code
     */
    public static void main(String[] arg) {
		log.debug(">>> Entering main(arg={})", arg);
        SinglyLinkedList list = new SinglyLinkedList();
        assert list.isEmpty();
		log.debug("main(arg={}): list → {}", arg, list);
        assert list.size() == 0 && list.count() == 0;
        assert list.toString().isEmpty();

        /* Test insert function */
        list.insertHead(5);
        list.insertHead(7);
        list.insertHead(10);
        list.insert(3);
        list.insertNth(1, 4);
        assert list.toString().equals("10->7->5->3->1");
        System.out.println(list);
        /* Test search function */
        assert list.search(10) && list.search(5) && list.search(1) && !list.search(100);

        /* Test get function */
        assert list.getNth(0) == 10 && list.getNth(2) == 5 && list.getNth(4) == 1;

        /* Test delete function */
        list.deleteHead();
        list.deleteNth(1);
        list.delete();
        assert list.toString().equals("7->3");
        System.out.println(list);
        assert list.size == 2 && list.size() == list.count();

        list.clear();
        assert list.isEmpty();

        try {
            list.delete();
            assert false;
            /* this should not happen */
        } catch (Exception e) {
            assert true;
            /* this should happen */
        }

        SinglyLinkedList instance = new SinglyLinkedList();
        SinglyLinkedListNode head = new SinglyLinkedListNode(0, new SinglyLinkedListNode(2, new SinglyLinkedListNode(3, new SinglyLinkedListNode(3, new SinglyLinkedListNode(4)))));
		log.debug("main(arg={}): head → {}", arg, head);
		log.debug("main(arg={}): instance → {}", arg, instance);
        instance.setHead(head);
        instance.deleteDuplicates();
        instance.print();
		log.debug("<<< Exiting main(arg={})", arg);
    }

    @Override
    public Iterator<Integer> iterator() {
		log.debug(">>> Entering iterator()");
		log.debug("<<< Exiting iterator()");
        return new SinglyLinkedListIterator();
    }

    private class SinglyLinkedListIterator implements Iterator<Integer> {
        private SinglyLinkedListNode current;

        SinglyLinkedListIterator() {
			log.debug(">>> Entering SinglyLinkedListIterator()");
            current = head;
			log.debug("<<< Exiting SinglyLinkedListIterator()");
        }

        @Override
        public boolean hasNext() {
			log.debug(">>> Entering hasNext()");
			log.debug("<<< Exiting hasNext()");
            return current != null;
        }

        @Override
        public Integer next() {
            if (!hasNext()) {
				log.warn("Throwing NoSuchElementException from next()");
                throw new NoSuchElementException();
            }
            final var value = current.value;
            current = current.next;
			log.debug("next(): current → {}", current);
            return value;
        }
    }
}
