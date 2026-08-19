package com.thealgorithms.sorts;

import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SortUtilsRandomGenerator {
	private static final Logger log = LoggerFactory.getLogger(SortUtilsRandomGenerator.class);
    private SortUtilsRandomGenerator() {
	log.debug(">>> Entering SortUtilsRandomGenerator()");
    }

    private static final Random RANDOM;
    private static final long SEED;

    static {
        SEED = System.currentTimeMillis();
        RANDOM = new Random(SEED);
    }

    /**
     * Function to generate array of double values, with predefined size.
     *
     * @param size result array size
     * @return array of Double values, randomly generated, each element is between [0, 1)
     */
    public static Double[] generateArray(int size) {
		log.debug(">>> Entering generateArray(size={})", size);
        Double[] arr = new Double[size];
        for (int i = 0; i < size; i++) {
            arr[i] = generateDouble();
        }
		log.debug("<<< Exiting generateArray(size={})", size);
        return arr;
    }

    /**
     * Function to generate Double value.
     *
     * @return Double value [0, 1)
     */
    public static Double generateDouble() {
		log.debug(">>> Entering generateDouble()");
		log.debug("<<< Exiting generateDouble()");
        return RANDOM.nextDouble();
    }

    /**
     * Function to generate int value.
     *
     * @return int value [0, n)
     */
    public static int generateInt(int n) {
		log.debug(">>> Entering generateInt(n={})", n);
		log.debug("<<< Exiting generateInt(n={})", n);
        return RANDOM.nextInt(n);
    }
}
