package com.thealgorithms.audiofilters;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * N-Order IIR Filter Assumes inputs are normalized to [-1, 1]
 *
 * Based on the difference equation from
 * <a href="https://en.wikipedia.org/wiki/Infinite_impulse_response">Wikipedia link</a>
 */
public class IIRFilter {
private static final Logger log = LoggerFactory.getLogger(IIRFilter.class);

    private final int order;
    private final double[] coeffsA;
    private final double[] coeffsB;
    private final double[] historyX;
    private final double[] historyY;

    /**
     * Construct an IIR Filter
     *
     * @param order the filter's order
     * @throws IllegalArgumentException if order is zero or less
     */
    public IIRFilter(int order) throws IllegalArgumentException {
		log.debug(">>> Entering IIRFilter(order={})", order);
        if (order < 1) {
			log.warn("Throwing IllegalArgumentException from IIRFilter(order={})", order);
            throw new IllegalArgumentException("order must be greater than zero");
        }

        this.order = order;
        coeffsA = new double[order + 1];
		log.debug("IIRFilter(order={}): this.order → {}", order, this.order);
		log.debug("IIRFilter(order={}): coeffsA → {}", order, coeffsA);
        coeffsB = new double[order + 1];

		log.debug("IIRFilter(order={}): coeffsB → {}", order, coeffsB);
        // Sane defaults
        coeffsA[0] = 1.0;
        coeffsB[0] = 1.0;

        historyX = new double[order];
		log.debug("IIRFilter(order={}): historyX → {}", order, historyX);
        historyY = new double[order];
		log.debug("<<< Exiting IIRFilter(order={})", order);
    }

    /**
     * Set coefficients
     *
     * @param aCoeffs Denominator coefficients
     * @param bCoeffs Numerator coefficients
     * @throws IllegalArgumentException if {@code aCoeffs} or {@code bCoeffs} is
     * not of size {@code order}, or if {@code aCoeffs[0]} is 0.0
     */
    public void setCoeffs(double[] aCoeffs, double[] bCoeffs) throws IllegalArgumentException {
		log.debug(">>> Entering setCoeffs(aCoeffs={},bCoeffs={})", aCoeffs, bCoeffs);
        if (aCoeffs.length != order) {
			log.warn("Throwing IllegalArgumentException from setCoeffs(aCoeffs={},bCoeffs={})", aCoeffs, bCoeffs);
            throw new IllegalArgumentException("aCoeffs must be of size " + order + ", got " + aCoeffs.length);
        }

        if (aCoeffs[0] == 0.0) {
            throw new IllegalArgumentException("aCoeffs.get(0) must not be zero");
        }

        if (bCoeffs.length != order) {
            throw new IllegalArgumentException("bCoeffs must be of size " + order + ", got " + bCoeffs.length);
        }

        for (int i = 0; i < order; i++) {
            coeffsA[i] = aCoeffs[i];
            coeffsB[i] = bCoeffs[i];
        }
		log.debug("<<< Exiting setCoeffs(aCoeffs={},bCoeffs={})", aCoeffs, bCoeffs);
    }

    /**
     * Process a single sample
     *
     * @param sample the sample to process
     * @return the processed sample
     */
    public double process(double sample) {
		log.debug(">>> Entering process(sample={})", sample);
        double result = 0.0;

		log.debug("process(sample={}): result → {}", sample, result);
        // Process
        for (int i = 1; i <= order; i++) {
            result += (coeffsB[i] * historyX[i - 1] - coeffsA[i] * historyY[i - 1]);
        }
        result = (result + coeffsB[0] * sample) / coeffsA[0];

        // Feedback
        for (int i = order - 1; i > 0; i--) {
            historyX[i] = historyX[i - 1];
            historyY[i] = historyY[i - 1];
        }

        historyX[0] = sample;
        historyY[0] = result;

		log.debug("<<< Exiting process(sample={})", sample);
        return result;
    }
}
