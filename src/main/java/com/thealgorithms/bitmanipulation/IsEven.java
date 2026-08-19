package com.thealgorithms.bitmanipulation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Checks whether a number is even
 * @author Bama Charan Chhandogi (https://github.com/BamaCharanChhandogi)
 */

public final class IsEven {
	private static final Logger log = LoggerFactory.getLogger(IsEven.class);
    private IsEven() {
	log.debug(">>> Entering IsEven()");
    }
    public static boolean isEven(int number) {
		log.debug(">>> Entering isEven(number={})", number);
		log.debug("<<< Exiting isEven(number={})", number);
        return (number & 1) == 0;
    }
}
