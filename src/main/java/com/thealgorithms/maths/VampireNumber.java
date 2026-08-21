package com.thealgorithms.maths;

import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * In number theory, a vampire number (or true vampire number) is a composite
 * natural number with an even number of digits, that can be factored into two
 * natural numbers each with half as many digits as the original number and not
 * both with trailing zeroes, where the two factors contain precisely all the
 * digits of the original number, in any order, counting multiplicity. The first
 * vampire number is 1260 = 21 × 60.
 *
 * @see <a href='https://en.wikipedia.org/wiki/Vampire_number'>Vampire number on Wikipedia</a>
 */
public final class VampireNumber {
	private static final Logger log = LoggerFactory.getLogger(VampireNumber.class);
    // Forbid instantiation.
    private VampireNumber() {
	log.debug(">>> Entering VampireNumber()");
    }

    static boolean isVampireNumber(int a, int b, boolean ignorePseudoVampireNumbers) {
		log.debug(">>> Entering isVampireNumber(a={},b={},ignorePseudoVampireNumbers={})", a, b, ignorePseudoVampireNumbers);
        // Pseudo vampire numbers don't have to be of n/2 digits. E.g., 126 = 6 x 21 is such a number.
        if (ignorePseudoVampireNumbers && String.valueOf(a).length() != String.valueOf(b).length()) {
            return false;
        }

        String mulDigits = splitIntoSortedDigits(a * b);
		log.debug("isVampireNumber(a={},b={},ignorePseudoVampireNumbers={}): mulDigits → {}", a, b, ignorePseudoVampireNumbers, mulDigits);
        String factorDigits = splitIntoSortedDigits(a, b);
		log.debug("isVampireNumber(a={},b={},ignorePseudoVampireNumbers={}): factorDigits → {}", a, b, ignorePseudoVampireNumbers, factorDigits);

		log.debug("<<< Exiting isVampireNumber(a={},b={},ignorePseudoVampireNumbers={})", a, b, ignorePseudoVampireNumbers);
        return mulDigits.equals(factorDigits);
    }

    // Method to split a pair of numbers to digits and sort them in the ascending order.
    static String splitIntoSortedDigits(int... nums) {
		log.debug(">>> Entering splitIntoSortedDigits(nums={})", nums);
        // Collect all digits in a list.
        ArrayList<Integer> digits = new ArrayList<>();
		log.debug("splitIntoSortedDigits(nums={}): digits → {}", nums, digits);
        for (int num : nums) {
            while (num > 0) {
                digits.add(num % 10);
                num /= 10;
            }
        }

        // Sort all digits and convert to String.
        StringBuilder res = new StringBuilder();
		log.debug("splitIntoSortedDigits(nums={}): res → {}", nums, res);
        digits.stream().sorted().forEach(res::append);
		log.debug("<<< Exiting splitIntoSortedDigits(nums={})", nums);
        return res.toString();
    }
}
