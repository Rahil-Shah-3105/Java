package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AbsoluteValue {
	private static final Logger log = LoggerFactory.getLogger(AbsoluteValue.class);
    private AbsoluteValue() {
	log.debug(">>> Entering AbsoluteValue()");
    }

    /**
     * Returns the absolute value of a number.
     *
     * @param number The number to be transformed
     * @return The absolute value of the {@code number}
     */
    public static int getAbsValue(int number) {
		log.debug(">>> Entering getAbsValue(number={})", number);
		log.debug("<<< Exiting getAbsValue(number={})", number);
        return Math.abs(number);
    }
}
