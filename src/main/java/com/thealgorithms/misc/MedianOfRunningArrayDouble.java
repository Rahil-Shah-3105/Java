package com.thealgorithms.misc;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MedianOfRunningArrayDouble extends MedianOfRunningArray<Double> {
	private static final Logger log = LoggerFactory.getLogger(MedianOfRunningArrayDouble.class);
    @Override
    public Double calculateAverage(final Double a, final Double b) {
		log.debug(">>> Entering calculateAverage(a={},b={})", a, b);
		log.debug("<<< Exiting calculateAverage(a={},b={})", a, b);
        return (a + b) / 2.0d;
    }
}
