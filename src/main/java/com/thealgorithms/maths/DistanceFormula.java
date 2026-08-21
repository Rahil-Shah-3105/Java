package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DistanceFormula {
	private static final Logger log = LoggerFactory.getLogger(DistanceFormula.class);
    private DistanceFormula() {
	log.debug(">>> Entering DistanceFormula()");
    }

    public static double euclideanDistance(double x1, double y1, double x2, double y2) {
		log.debug(">>> Entering euclideanDistance(x1={},y1={},x2={},y2={})", x1, y1, x2, y2);
        double dX = Math.pow(x2 - x1, 2);
		log.debug("euclideanDistance(x1={},y1={},x2={},y2={}): dX → {}", x1, y1, x2, y2, dX);
        double dY = Math.pow(y2 - x1, 2);
		log.debug("euclideanDistance(x1={},y1={},x2={},y2={}): dY → {}", x1, y1, x2, y2, dY);
		log.debug("<<< Exiting euclideanDistance(x1={},y1={},x2={},y2={})", x1, y1, x2, y2);
        return Math.sqrt(dX + dY);
    }

    public static double manhattanDistance(double x1, double y1, double x2, double y2) {
		log.debug(">>> Entering manhattanDistance(x1={},y1={},x2={},y2={})", x1, y1, x2, y2);
		log.debug("<<< Exiting manhattanDistance(x1={},y1={},x2={},y2={})", x1, y1, x2, y2);
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    public static int hammingDistance(int[] b1, int[] b2) {
		log.debug(">>> Entering hammingDistance(b1={},b2={})", b1, b2);
        int d = 0;

        if (b1.length != b2.length) {
            return -1; // error, both arrays must have the same length
        }

        for (int i = 0; i < b1.length; i++) {
            d += Math.abs(b1[i] - b2[i]);
        }

		log.debug("<<< Exiting hammingDistance(b1={},b2={})", b1, b2);
        return d;
    }

    public static double minkowskiDistance(double[] p1, double[] p2, int p) {
		log.debug(">>> Entering minkowskiDistance(p1={},p2={},p={})", p1, p2, p);
        double d = 0;
        double distance = 0.0;
		log.debug("minkowskiDistance(p1={},p2={},p={}): distance → {}", p1, p2, p, distance);
		log.debug("minkowskiDistance(p1={},p2={},p={}): d → {}", p1, p2, p, d);

        if (p1.length != p2.length) {
            return -1; // error, both arrays must have the same length
        }

        for (int i = 0; i < p1.length; i++) {
            distance += Math.abs(Math.pow(p1[i] - p2[i], p));
        }

        distance = Math.pow(distance, (double) 1 / p);
        d = distance;
		log.debug("<<< Exiting minkowskiDistance(p1={},p2={},p={})", p1, p2, p);
        return d;
    }
}
