package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MinValue {
	private static final Logger log = LoggerFactory.getLogger(MinValue.class);
    private MinValue() {
	log.debug(">>> Entering MinValue()");
    }
    /**
     * Returns the smaller of two {@code int} values. That is, the result the
     * argument closer to the value of {@link Integer#MIN_VALUE}. If the
     * arguments have the same value, the result is that same value.
     *
     * @param a an argument.
     * @param b another argument.
     * @return the smaller of {@code a} and {@code b}.
     */
    public static int min(int a, int b) {
		log.debug(">>> Entering min(a={},b={})", a, b);
		log.debug("<<< Exiting min(a={},b={})", a, b);
        return a <= b ? a : b;
    }
}
