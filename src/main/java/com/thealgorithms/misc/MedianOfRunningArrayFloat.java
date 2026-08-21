package com.thealgorithms.misc;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MedianOfRunningArrayFloat extends MedianOfRunningArray<Float> {
	private static final Logger log = LoggerFactory.getLogger(MedianOfRunningArrayFloat.class);
    @Override
    public Float calculateAverage(final Float a, final Float b) {
		log.debug(">>> Entering calculateAverage(a={},b={})", a, b);
		log.debug("<<< Exiting calculateAverage(a={},b={})", a, b);
        return (a + b) / 2.0f;
    }
}
