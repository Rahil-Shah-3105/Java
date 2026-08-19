package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class to check if three integers form a Pythagorean triple.
 * A Pythagorean triple consists of three positive integers a, b, and c,
 * such that a² + b² = c².
 *
 * Common examples:
private static final Logger log = LoggerFactory.getLogger(PythagoreanTriple.class);
 * - (3, 4, 5)
 * - (5, 12, 13)
 *
 * Reference: https://en.wikipedia.org/wiki/Pythagorean_triple
 */
public final class PythagoreanTriple {

    private PythagoreanTriple() {
	log.debug(">>> Entering PythagoreanTriple()");
    }

    /**
     * Checks whether three integers form a Pythagorean triple.
     * The order of parameters does not matter.
     *
     * @param a one side length
     * @param b another side length
     * @param c another side length
     * @return {@code true} if (a, b, c) can form a Pythagorean triple, otherwise {@code false}
     */
    public static boolean isPythagTriple(int a, int b, int c) {
		log.debug(">>> Entering isPythagTriple(a={},b={},c={})", a, b, c);
        if (a <= 0 || b <= 0 || c <= 0) {
            return false;
        }

        // Sort the sides so the largest is treated as hypotenuse
        int[] sides = {a, b, c};
        java.util.Arrays.sort(sides);

        int x = sides[0];
        int y = sides[1];
        int hypotenuse = sides[2];

		log.debug("<<< Exiting isPythagTriple(a={},b={},c={})", a, b, c);
        return x * x + y * y == hypotenuse * hypotenuse;
    }
}
