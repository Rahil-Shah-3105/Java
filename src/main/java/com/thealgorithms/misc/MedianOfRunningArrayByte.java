package com.thealgorithms.misc;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MedianOfRunningArrayByte extends MedianOfRunningArray<Byte> {
	private static final Logger log = LoggerFactory.getLogger(MedianOfRunningArrayByte.class);
    @Override
    public Byte calculateAverage(final Byte a, final Byte b) {
		log.debug(">>> Entering calculateAverage(a={},b={})", a, b);
		log.debug("<<< Exiting calculateAverage(a={},b={})", a, b);
        return (byte) ((a + b) / 2);
    }
}
