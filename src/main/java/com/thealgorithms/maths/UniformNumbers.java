package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A positive integer is considered uniform if all
 * of its digits are equal. For example, 222 is uniform,
 * while 223 is not.
 * Given two positive integers a and b, determine the
 * number of uniform integers between a and b.
 */
public final class UniformNumbers {
	private static final Logger log = LoggerFactory.getLogger(UniformNumbers.class);
    // Private constructor to prevent instantiation of the utility class
    private UniformNumbers() {
		log.debug(">>> Entering UniformNumbers()");
        // Prevent instantiation
		log.debug("<<< Exiting UniformNumbers()");
    }
    /**
     * This function will find the number of uniform numbers
     * from 1 to num
     * @param num upper limit to find the uniform numbers
     * @return the count of uniform numbers between 1 and num
     */
    public static int uniformNumbers(int num) {
		log.debug(">>> Entering uniformNumbers(num={})", num);
        String numStr = Integer.toString(num);
        int uniformCount = (numStr.length() - 1) * 9;
		log.debug("uniformNumbers(num={}): uniformCount → {}", num, uniformCount);
        int finalUniform = Integer.parseInt(String.valueOf(numStr.charAt(0)).repeat(numStr.length()));
		log.debug("uniformNumbers(num={}): finalUniform → {}", num, finalUniform);
		log.debug("uniformNumbers(num={}): numStr → {}", num, numStr);

        if (finalUniform <= num) {
            uniformCount += Integer.parseInt(String.valueOf(numStr.charAt(0)));
        } else {
            uniformCount += Integer.parseInt(String.valueOf(numStr.charAt(0))) - 1;
        }

		log.debug("<<< Exiting uniformNumbers(num={})", num);
        return uniformCount;
    }
    /**
     * This function will calculate the number of uniform numbers
     * between a and b
     * @param a lower bound of range
     * @param b upper bound of range
     * @return  the count of uniform numbers between a and b
     */
    public static int countUniformIntegers(int a, int b) {
		log.debug(">>> Entering countUniformIntegers(a={},b={})", a, b);
        if (b > a && b > 0 && a > 0) {
            return uniformNumbers(b) - uniformNumbers(a - 1);
        } else if (b == a) {
            return 1;
        } else {
			log.debug("<<< Exiting countUniformIntegers(a={},b={})", a, b);
            return 0;
        }
    }
}
