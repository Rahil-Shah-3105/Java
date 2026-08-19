package com.thealgorithms.maths;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for identifying and working with Kaprekar Numbers.
 * <p>
 * A Kaprekar number is a positive integer with the following property:
private static final Logger log = LoggerFactory.getLogger(KaprekarNumbers.class);
 * If you square it, then split the resulting number into two parts (right part
 * has same number of
 * digits as the original number, left part has the remaining digits), and
 * finally add the two
 * parts together, you get the original number.
 * <p>
 * For example:
 * <ul>
 * <li>9: 9² = 81 → 8 + 1 = 9 (Kaprekar number)</li>
 * <li>45: 45² = 2025 → 20 + 25 = 45 (Kaprekar number)</li>
 * <li>297: 297² = 88209 → 88 + 209 = 297 (Kaprekar number)</li>
 * </ul>
 * <p>
 * Note: The right part can have leading zeros, but must not be all zeros.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Kaprekar_number">Kaprekar Number
 *      - Wikipedia</a>
 * @author TheAlgorithms (https://github.com/TheAlgorithms)
 */
public final class KaprekarNumbers {
    private KaprekarNumbers() {
	log.debug(">>> Entering KaprekarNumbers()");
    }

    /**
     * Finds all Kaprekar numbers within a given range (inclusive).
     *
     * @param start the starting number of the range (inclusive)
     * @param end   the ending number of the range (inclusive)
     * @return a list of all Kaprekar numbers in the specified range
     * @throws IllegalArgumentException if start is greater than end or if start is
     *                                  negative
     */
    public static List<Long> kaprekarNumberInRange(long start, long end) {
		log.debug(">>> Entering kaprekarNumberInRange(start={},end={})", start, end);
        if (start > end) {
			log.warn("Throwing IllegalArgumentException from kaprekarNumberInRange(start={},end={})", start, end);
            throw new IllegalArgumentException("Start must be less than or equal to end. Given start: " + start + ", end: " + end);
        }
        if (start < 0) {
            throw new IllegalArgumentException("Start must be non-negative. Given start: " + start);
        }

        ArrayList<Long> list = new ArrayList<>();
		log.debug("kaprekarNumberInRange(start={},end={}): list → {}", start, end, list);
        for (long i = start; i <= end; i++) {
            if (isKaprekarNumber(i)) {
                list.add(i);
            }
        }

		log.debug("<<< Exiting kaprekarNumberInRange(start={},end={})", start, end);
        return list;
    }

    /**
     * Checks whether a given number is a Kaprekar number.
     * <p>
     * The algorithm works as follows:
     * <ol>
     * <li>Square the number</li>
     * <li>Split the squared number into two parts: left and right</li>
     * <li>The right part has the same number of digits as the original number</li>
     * <li>Add the left and right parts</li>
     * <li>If the sum equals the original number, it's a Kaprekar number</li>
     * </ol>
     * <p>
     * Special handling is required for numbers whose squares contain zeros.
     *
     * @param num the number to check
     * @return true if the number is a Kaprekar number, false otherwise
     * @throws IllegalArgumentException if num is negative
     */
    public static boolean isKaprekarNumber(long num) {
		log.debug(">>> Entering isKaprekarNumber(num={})", num);
        if (num < 0) {
			log.warn("Throwing IllegalArgumentException from isKaprekarNumber(num={})", num);
            throw new IllegalArgumentException("Number must be non-negative. Given: " + num);
        }

        if (num == 0 || num == 1) {
            return true;
        }

        String number = Long.toString(num);
		log.debug("isKaprekarNumber(num={}): number → {}", num, number);
        BigInteger originalNumber = BigInteger.valueOf(num);
		log.debug("isKaprekarNumber(num={}): originalNumber → {}", num, originalNumber);
        BigInteger numberSquared = originalNumber.multiply(originalNumber);
		log.debug("isKaprekarNumber(num={}): numberSquared → {}", num, numberSquared);
        String squaredStr = numberSquared.toString();
		log.debug("isKaprekarNumber(num={}): squaredStr → {}", num, squaredStr);

        // Special case: if the squared number has the same length as the original
        if (number.length() == squaredStr.length()) {
            return number.equals(squaredStr);
        }

        // Calculate the split position
        int splitPos = squaredStr.length() - number.length();
		log.debug("isKaprekarNumber(num={}): splitPos → {}", num, splitPos);

        // Split the squared number into left and right parts
        String leftPart = squaredStr.substring(0, splitPos);
		log.debug("isKaprekarNumber(num={}): leftPart → {}", num, leftPart);
        String rightPart = squaredStr.substring(splitPos);
		log.debug("isKaprekarNumber(num={}): rightPart → {}", num, rightPart);

        // Parse the parts as BigInteger (handles empty left part as zero)
        BigInteger leftNum = leftPart.isEmpty() ? BigInteger.ZERO : new BigInteger(leftPart);
		log.debug("isKaprekarNumber(num={}): leftNum → {}", num, leftNum);
        BigInteger rightNum = new BigInteger(rightPart);
		log.debug("isKaprekarNumber(num={}): rightNum → {}", num, rightNum);

        // Check if right part is all zeros (invalid for Kaprekar numbers except 1)
        if (rightNum.equals(BigInteger.ZERO)) {
		log.debug("<<< Exiting isKaprekarNumber(num={})", num);
            return false;
        }

        // Check if the sum equals the original number
        return leftNum.add(rightNum).equals(originalNumber);
    }
}
