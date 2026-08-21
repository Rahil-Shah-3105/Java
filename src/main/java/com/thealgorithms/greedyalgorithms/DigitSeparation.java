package com.thealgorithms.greedyalgorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class provides methods to separate the digits of a large positive number into a list.
 */
public class DigitSeparation {
	private static final Logger log = LoggerFactory.getLogger(DigitSeparation.class);
    public DigitSeparation() {
	log.debug(">>> Entering DigitSeparation()");
    }
    /**
     * Separates the digits of a large positive number into a list in reverse order.
     * @param largeNumber The large number to separate digits from.
     * @return A list of digits in reverse order.
     */
    public List<Long> digitSeparationReverseOrder(long largeNumber) {
		log.debug(">>> Entering digitSeparationReverseOrder(largeNumber={})", largeNumber);
        List<Long> result = new ArrayList<>();
        if (largeNumber != 0) {
			log.debug("digitSeparationReverseOrder(largeNumber={}): result → {}", largeNumber, result);
            while (largeNumber != 0) {
                result.add(Math.abs(largeNumber % 10));
                largeNumber = largeNumber / 10;
            }
        } else {
            result.add(0L);
        }
		log.debug("<<< Exiting digitSeparationReverseOrder(largeNumber={})", largeNumber);
        return result;
    }
    /**
     * Separates the digits of a large positive number into a list in forward order.
     * @param largeNumber The large number to separate digits from.
     * @return A list of digits in forward order.
     */
    public List<Long> digitSeparationForwardOrder(long largeNumber) {
		log.debug(">>> Entering digitSeparationForwardOrder(largeNumber={})", largeNumber);
        List<Long> result = this.digitSeparationReverseOrder(largeNumber);
        Collections.reverse(result);
		log.debug("digitSeparationForwardOrder(largeNumber={}): result → {}", largeNumber, result);
		log.debug("<<< Exiting digitSeparationForwardOrder(largeNumber={})", largeNumber);
        return result;
    }
}
