package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MaxValue {
	private static final Logger log = LoggerFactory.getLogger(MaxValue.class);
    private MaxValue() {
	log.debug(">>> Entering MaxValue()");
    }
    /**
     * Returns the greater of two {@code int} values. That is, the result is the
     * argument closer to the value of {@link Integer#MAX_VALUE}. If the
     * arguments have the same value, the result is that same value.
     *
     * @param a an argument.
     * @param b another argument.
     * @return the larger of {@code a} and {@code b}.
     */
    public static int max(int a, int b) {
		log.debug(">>> Entering max(a={},b={})", a, b);
		log.debug("<<< Exiting max(a={},b={})", a, b);
        return a >= b ? a : b;
    }
}
