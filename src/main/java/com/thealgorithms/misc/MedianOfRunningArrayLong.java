package com.thealgorithms.misc;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MedianOfRunningArrayLong extends MedianOfRunningArray<Long> {
	private static final Logger log = LoggerFactory.getLogger(MedianOfRunningArrayLong.class);
    @Override
    public Long calculateAverage(final Long a, final Long b) {
		log.debug(">>> Entering calculateAverage(a={},b={})", a, b);
		log.debug("<<< Exiting calculateAverage(a={},b={})", a, b);
        return (a + b) / 2L;
    }
}
