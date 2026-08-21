package com.thealgorithms.greedyalgorithms;

import java.util.Collections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * BinaryAddition class to perform binary addition of two binary strings.
 */
public class BinaryAddition {
	private static final Logger log = LoggerFactory.getLogger(BinaryAddition.class);
    /**
     * Computes the sum of two binary characters and a carry.
     * @param a First binary character ('0' or '1').
     * @param b Second binary character ('0' or '1').
     * @param carry The carry from the previous operation ('0' or '1').
     * @return The sum as a binary character ('0' or '1').
     */
    public char sum(char a, char b, char carry) {
		log.debug(">>> Entering sum(a={},b={},carry={})", a, b, carry);
        int count = 0;
        if (a == '1') {
			log.debug("sum(a={},b={},carry={}): count → {}", a, b, carry, count);
            count++;
        }
        if (b == '1') {
            count++;
        }
        if (carry == '1') {
            count++;
        }
		log.debug("<<< Exiting sum(a={},b={},carry={})", a, b, carry);
        return count % 2 == 0 ? '0' : '1';
    }
    /**
     * Computes the carry for the next higher bit from two binary characters and a carry.
     * @param a First binary character ('0' or '1').
     * @param b Second binary character ('0' or '1').
     * @param carry The carry from the previous operation ('0' or '1').
     * @return The carry for the next bit ('0' or '1').
     */
    public char carry(char a, char b, char carry) {
		log.debug(">>> Entering carry(a={},b={},carry={})", a, b, carry);
        int count = 0;
        if (a == '1') {
			log.debug("carry(a={},b={},carry={}): count → {}", a, b, carry, count);
            count++;
        }
        if (b == '1') {
            count++;
        }
        if (carry == '1') {
            count++;
        }
		log.debug("<<< Exiting carry(a={},b={},carry={})", a, b, carry);
        return count >= 2 ? '1' : '0';
    }
    /**
     * Adds two binary strings and returns their sum as a binary string.
     * @param a First binary string.
     * @param b Second binary string.
     * @return Binary string representing the sum of the two binary inputs.
     */
    public String addBinary(String a, String b) {
		log.debug(">>> Entering addBinary(a={},b={})", a, b);
        // Padding the shorter string with leading zeros
        int maxLength = Math.max(a.length(), b.length());
		log.debug("addBinary(a={},b={}): maxLength → {}", a, b, maxLength);
        a = String.join("", Collections.nCopies(maxLength - a.length(), "0")) + a;
		log.debug("addBinary(a={},b={}): a → {}", a, b, a);
        b = String.join("", Collections.nCopies(maxLength - b.length(), "0")) + b;
		log.debug("addBinary(a={},b={}): b → {}", a, b, b);
        StringBuilder result = new StringBuilder();
		log.debug("addBinary(a={},b={}): result → {}", a, b, result);
        char carry = '0';
		log.debug("addBinary(a={},b={}): carry → {}", a, b, carry);
        // Iterating over the binary strings from the least significant to the most significant bit
        for (int i = maxLength - 1; i >= 0; i--) {
            char sum = sum(a.charAt(i), b.charAt(i), carry);
			log.debug("addBinary(a={},b={}): sum → {}", a, b, sum);
            carry = carry(a.charAt(i), b.charAt(i), carry);
            result.append(sum);
        }
        // If there's a remaining carry, append it
        if (carry == '1') {
            result.append('1');
        }
        // Reverse the result as we constructed it from the least significant bit
		log.debug("<<< Exiting addBinary(a={},b={})", a, b);
        return result.reverse().toString();
    }
}
