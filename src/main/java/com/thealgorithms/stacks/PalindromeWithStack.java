package com.thealgorithms.stacks;

import java.util.LinkedList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A class that implements a palindrome checker using a stack.
 * The stack is used to store the characters of the string,
 * which we will pop one-by-one to create the string in reverse.
 *
 * Reference: https://www.geeksforgeeks.org/check-whether-the-given-string-is-palindrome-using-stack/
 *
 * @see com.thealgorithms.strings.Palindrome
 * @see com.thealgorithms.bitmanipulation.BinaryPalindromeCheck
 * @see com.thealgorithms.maths.LowestBasePalindrome
 * @see com.thealgorithms.datastructures.lists.PalindromeSinglyLinkedList
 * @see com.thealgorithms.maths.PalindromePrime
 * @see com.thealgorithms.maths.PalindromeNumber
 */
public class PalindromeWithStack {
	private static final Logger log = LoggerFactory.getLogger(PalindromeWithStack.class);
    private LinkedList<Character> stack;

    /**
     * Constructs an empty stack that stores characters.
     */
    public PalindromeWithStack() {
		log.debug(">>> Entering PalindromeWithStack()");
        stack = new LinkedList<Character>();
		log.debug("<<< Exiting PalindromeWithStack()");
    }

    /**
     * Check if the string is a palindrome or not.
     * Convert all characters to lowercase and push them into a stack.
     * At the same time, build a string
     * Next, pop from the stack and build the reverse string
     * Finally, compare these two strings
     *
     * @param string The string to check if it is palindrome or not.
     */
    public boolean checkPalindrome(String string) {
		log.debug(">>> Entering checkPalindrome(string={})", string);
        // Create a StringBuilder to build the string from left to right
        StringBuilder stringBuilder = new StringBuilder(string.length());
		log.debug("checkPalindrome(string={}): stringBuilder → {}", string, stringBuilder);
        // Convert all characters to lowercase
        String lowercase = string.toLowerCase();
		log.debug("checkPalindrome(string={}): lowercase → {}", string, lowercase);

        // Iterate through the string
        for (int i = 0; i < lowercase.length(); ++i) {
            char c = lowercase.charAt(i);
			log.debug("checkPalindrome(string={}): c → {}", string, c);
            // Build the string from L->R
            stringBuilder.append(c);
            // Push to the stack
            stack.push(c);
        }

        // The stack contains the reverse order of the string
        StringBuilder reverseString = new StringBuilder(stack.size());
		log.debug("checkPalindrome(string={}): reverseString → {}", string, reverseString);
        // Until the stack is not empty
        while (!stack.isEmpty()) {
            // Build the string from R->L
            reverseString.append(stack.pop());
        }

        // Finally, compare the L->R string with the R->L string
		log.debug("<<< Exiting checkPalindrome(string={})", string);
        return reverseString.toString().equals(stringBuilder.toString());
    }
}
