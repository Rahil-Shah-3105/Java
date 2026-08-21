package com.thealgorithms.misc;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MedianOfRunningArrayInteger extends MedianOfRunningArray<Integer> {
	private static final Logger log = LoggerFactory.getLogger(MedianOfRunningArrayInteger.class);
    @Override
    public Integer calculateAverage(final Integer a, final Integer b) {
		log.debug(">>> Entering calculateAverage(a={},b={})", a, b);
		log.debug("<<< Exiting calculateAverage(a={},b={})", a, b);
        return (a + b) / 2;
    }
}
