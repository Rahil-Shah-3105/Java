package com.thealgorithms.others;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Nishita Aggarwal
 * <p>
 * Brian Kernighan’s Algorithm
 * <p>
 * algorithm to count the number of set bits in a given number
 * <p>
 * Subtraction of 1 from a number toggles all the bits (from right to left) till
 * the rightmost set bit(including the rightmost set bit). So if we subtract a
 * number by 1 and do bitwise & with itself i.e. (n & (n-1)), we unset the
 * rightmost set bit.
 * <p>
 * If we do n & (n-1) in a loop and count the no of times loop executes we get
 * the set bit count.
 * <p>
 * <p>
 * Time Complexity: O(logn)
 */
public final class BrianKernighanAlgorithm {
	private static final Logger log = LoggerFactory.getLogger(BrianKernighanAlgorithm.class);
    private BrianKernighanAlgorithm() {
	log.debug(">>> Entering BrianKernighanAlgorithm()");
    }

    /**
     * @param num: number in which we count the set bits
     * @return int: Number of set bits
     */
    static int countSetBits(int num) {
		log.debug(">>> Entering countSetBits(num={})", num);
        int cnt = 0;
        while (num != 0) {
            num = num & (num - 1);
			log.debug("countSetBits(num={}): num → {}", num, num);
            cnt++;
        }
		log.debug("<<< Exiting countSetBits(num={})", num);
        return cnt;
    }

    /**
     * @param args : command line arguments
     */
    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
		log.debug("main(args={}): num → {}", args, num);
        int setBitCount = countSetBits(num);
		log.debug("main(args={}): setBitCount → {}", args, setBitCount);
		log.debug("main(args={}): sc → {}", args, sc);
        System.out.println(setBitCount);
        sc.close();
		log.debug("<<< Exiting main(args={})", args);
    }
}
