package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Is a common mathematics concept to find the smallest value number
 * that can be divide using either number without having the remainder.
 * https://maticschool.blogspot.com/2013/11/find-least-common-multiple-lcm.html
 * @author LauKinHoong
 */
public final class LeastCommonMultiple {
	private static final Logger log = LoggerFactory.getLogger(LeastCommonMultiple.class);
    private LeastCommonMultiple() {
	log.debug(">>> Entering LeastCommonMultiple()");
    }

    /**
     * Finds the least common multiple of two numbers.
     *
     * @param num1 The first number.
     * @param num2 The second number.
     * @return The least common multiple of num1 and num2.
     */
    public static int lcm(int num1, int num2) {
		log.debug(">>> Entering lcm(num1={},num2={})", num1, num2);
        int high;
        int num3;
        int cmv = 0;
		log.debug("lcm(num1={},num2={}): cmv → {}", num1, num2, cmv);

        if (num1 > num2) {
            high = num1;
            num3 = num1;
        } else {
            high = num2;
			log.debug("lcm(num1={},num2={}): high → {}", num1, num2, high);
            num3 = num2;
        }
		log.debug("lcm(num1={},num2={}): num3 → {}", num1, num2, num3);

        while (num1 != 0) {
            if (high % num1 == 0 && high % num2 == 0) {
                cmv = high;
                break;
            }
            high += num3;
        }
		log.debug("<<< Exiting lcm(num1={},num2={})", num1, num2);
        return cmv;
    }
}
