package com.thealgorithms.maths;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A class to check and generate palindromic prime numbers.
 * A palindromic prime is a prime number that is also a palindromic number.
 *
 * @see com.thealgorithms.strings.Palindrome
 * @see com.thealgorithms.stacks.PalindromeWithStack
 * @see com.thealgorithms.bitmanipulation.BinaryPalindromeCheck
 * @see com.thealgorithms.maths.LowestBasePalindrome
 * @see com.thealgorithms.datastructures.lists.PalindromeSinglyLinkedList
 * @see com.thealgorithms.maths.PalindromeNumber
 */
public final class PalindromePrime {
	private static final Logger log = LoggerFactory.getLogger(PalindromePrime.class);
    private PalindromePrime() {
	log.debug(">>> Entering PalindromePrime()");
    }

    public static boolean prime(int num) {
		log.debug(">>> Entering prime(num={})", num);
        if (num < 2) {
            return false; // Handle edge case for numbers < 2
        }
        if (num == 2) {
            return true; // 2 is prime
        }
        if (num % 2 == 0) {
            return false; // Even numbers > 2 are not prime
        }

        for (int divisor = 3; divisor <= Math.sqrt(num); divisor += 2) {
			log.debug("prime(num={}): divisor → {}", num, divisor);
            if (num % divisor == 0) {
                return false;
            }
        }
		log.debug("<<< Exiting prime(num={})", num);
        return true;
    }

    public static int reverse(int n) {
		log.debug(">>> Entering reverse(n={})", n);
        int reverse = 0;
        while (n != 0) {
            reverse = reverse * 10 + (n % 10);
			log.debug("reverse(n={}): reverse → {}", n, reverse);
            n /= 10;
        }
		log.debug("<<< Exiting reverse(n={})", n);
        return reverse;
    }

    public static List<Integer> generatePalindromePrimes(int n) {
		log.debug(">>> Entering generatePalindromePrimes(n={})", n);
        List<Integer> palindromicPrimes = new ArrayList<>();
        if (n <= 0) {
			log.debug("generatePalindromePrimes(n={}): palindromicPrimes → {}", n, palindromicPrimes);
            return palindromicPrimes; // Handle case for 0 or negative input
        }

        palindromicPrimes.add(2); // 2 is the first palindromic prime
        int count = 1;
		log.debug("generatePalindromePrimes(n={}): count → {}", n, count);
        int num = 3;

        while (count < n) {
            if (num == reverse(num) && prime(num)) {
                palindromicPrimes.add(num);
                count++;
            }
            num += 2; // Skip even numbers
        }
		log.debug("<<< Exiting generatePalindromePrimes(n={})", n);
        return palindromicPrimes;
    }
}
