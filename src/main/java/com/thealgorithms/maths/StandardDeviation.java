package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StandardDeviation {
	private static final Logger log = LoggerFactory.getLogger(StandardDeviation.class);
    private StandardDeviation() {
	log.debug(">>> Entering StandardDeviation()");
    }

    public static double stdDev(double[] data) {
		log.debug(">>> Entering stdDev(data={})", data);
        double variance = 0;
        double avg = 0;
        for (int i = 0; i < data.length; i++) {
            avg += data[i];
        }
        avg /= data.length;
        for (int j = 0; j < data.length; j++) {
            variance += Math.pow((data[j] - avg), 2);
        }
        variance /= data.length;
		log.debug("<<< Exiting stdDev(data={})", data);
        return Math.sqrt(variance);
    }
}
