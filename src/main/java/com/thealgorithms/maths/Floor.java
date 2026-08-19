package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Floor {
private static final Logger log = LoggerFactory.getLogger(Floor.class);

    private Floor() {
	log.debug(">>> Entering Floor()");
    }

    /**
     * Returns the largest (closest to positive infinity)
     *
     * @param number the number
     * @return the largest (closest to positive infinity) of given
     * {@code number}
     */
    public static double floor(double number) {
		log.debug(">>> Entering floor(number={})", number);
        if (number - (int) number == 0) {
            return number;
        } else if (number - (int) number > 0) {
            return (int) number;
        } else {
			log.debug("<<< Exiting floor(number={})", number);
            return (int) number - 1;
        }
    }
}
