package com.thealgorithms.datastructures.lists;

import java.util.Stack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A simple way of knowing if a singly linked list is palindrome is to push all
 * the values into a Stack and then compare the list to popped vales from the
 * Stack.
 *
 * See more:
private static final Logger log = LoggerFactory.getLogger(PalindromeSinglyLinkedList.class);
 * https://www.geeksforgeeks.org/function-to-check-if-a-singly-linked-list-is-palindrome/
 *
 * @see com.thealgorithms.strings.Palindrome
 * @see com.thealgorithms.stacks.PalindromeWithStack
 * @see com.thealgorithms.bitmanipulation.BinaryPalindromeCheck
 * @see com.thealgorithms.maths.LowestBasePalindrome
 * @see com.thealgorithms.maths.PalindromePrime
 * @see com.thealgorithms.maths.PalindromeNumber
 */
@SuppressWarnings("rawtypes")
public final class PalindromeSinglyLinkedList {
    private PalindromeSinglyLinkedList() {
	log.debug(">>> Entering PalindromeSinglyLinkedList()");
    }

    public static boolean isPalindrome(final Iterable linkedList) {
		log.debug(">>> Entering isPalindrome(linkedList={})", linkedList);
        var linkedListValues = new Stack<>();

		log.debug("isPalindrome(linkedList={}): linkedListValues → {}", linkedList, linkedListValues);
        for (final var x : linkedList) {
            linkedListValues.push(x);
        }

        for (final var x : linkedList) {
            if (x != linkedListValues.pop()) {
                return false;
            }
        }

		log.debug("<<< Exiting isPalindrome(linkedList={})", linkedList);
        return true;
    }

    // Optimised approach with O(n) time complexity and O(1) space complexity

    public static boolean isPalindromeOptimised(Node head) {
		log.debug(">>> Entering isPalindromeOptimised(head={})", head);
        if (head == null || head.next == null) {
            return true;
        }
        Node slow = head;
		log.debug("isPalindromeOptimised(head={}): slow → {}", head, slow);
        Node fast = head;
		log.debug("isPalindromeOptimised(head={}): fast → {}", head, fast);
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node midNode = slow;

        Node prevNode = null;
		log.debug("isPalindromeOptimised(head={}): prevNode → {}", head, prevNode);
        Node currNode = midNode;
		log.debug("isPalindromeOptimised(head={}): currNode → {}", head, currNode);
        Node nextNode;
        while (currNode != null) {
            nextNode = currNode.next;
			log.debug("isPalindromeOptimised(head={}): nextNode → {}", head, nextNode);
            currNode.next = prevNode;
			log.debug("isPalindromeOptimised(head={}): currNode.next → {}", head, currNode.next);
            prevNode = currNode;
            currNode = nextNode;
        }
        Node left = head;
		log.debug("isPalindromeOptimised(head={}): left → {}", head, left);
        Node right = prevNode;
		log.debug("isPalindromeOptimised(head={}): right → {}", head, right);
        while (left != null && right != null) {
            if (left.val != right.val) {
                return false;
            }
            right = right.next;
            left = left.next;
        }
		log.debug("<<< Exiting isPalindromeOptimised(head={})", head);
        return true;
    }
    static class Node {
        int val;
        Node next;
        Node(int val) {
			log.debug(">>> Entering Node(val={})", val);
            this.val = val;
			log.debug("Node(val={}): this.val → {}", val, this.val);
            this.next = null;
			log.debug("<<< Exiting Node(val={})", val);
        }
    }
}
