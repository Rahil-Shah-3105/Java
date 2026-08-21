package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * https://en.wikipedia.org/wiki/Cube_(algebra)
 */
public final class PerfectCube {
	private static final Logger log = LoggerFactory.getLogger(PerfectCube.class);
    private PerfectCube() {
	log.debug(">>> Entering PerfectCube()");
    }

    /**
     * Check if a number is perfect cube or not
     *
     * @param number number to check
     * @return {@code true} if {@code number} is perfect cube, otherwise
     * {@code false}
     */
    public static boolean isPerfectCube(int number) {
		log.debug(">>> Entering isPerfectCube(number={})", number);
        number = Math.abs(number); // converting negative number to positive number
		log.debug("isPerfectCube(number={}): number → {}", number, number);
        int a = (int) Math.pow(number, 1.0 / 3);
		log.debug("isPerfectCube(number={}): a → {}", number, a);
		log.debug("<<< Exiting isPerfectCube(number={})", number);
        return a * a * a == number;
    }

    /**
     * Check if a number is perfect cube or not by using Math.cbrt function
     *
     * @param number number to check
     * @return {@code true} if {@code number} is perfect cube, otherwise
     * {@code false}
     */
    public static boolean isPerfectCubeMathCbrt(int number) {
		log.debug(">>> Entering isPerfectCubeMathCbrt(number={})", number);
        double cubeRoot = Math.cbrt(number);
		log.debug("isPerfectCubeMathCbrt(number={}): cubeRoot → {}", number, cubeRoot);
		log.debug("<<< Exiting isPerfectCubeMathCbrt(number={})", number);
        return cubeRoot == (int) cubeRoot;
    }
}
