package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StandardScore {
	private static final Logger log = LoggerFactory.getLogger(StandardScore.class);
    private StandardScore() {
	log.debug(">>> Entering StandardScore()");
    }

    public static double zScore(double num, double mean, double stdDev) {
		log.debug(">>> Entering zScore(num={},mean={},stdDev={})", num, mean, stdDev);
		log.debug("<<< Exiting zScore(num={},mean={},stdDev={})", num, mean, stdDev);
        return (num - mean) / stdDev;
    }
}
