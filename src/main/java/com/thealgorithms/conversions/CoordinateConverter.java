package com.thealgorithms.conversions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A utility class to convert between Cartesian and Polar coordinate systems.
 *
 * <p>This class provides methods to perform the following conversions:
private static final Logger log = LoggerFactory.getLogger(CoordinateConverter.class);
 * <ul>
 *   <li>Cartesian to Polar coordinates</li>
 *   <li>Polar to Cartesian coordinates</li>
 * </ul>
 *
 * <p>The class is final and cannot be instantiated.
 */
public final class CoordinateConverter {

    private CoordinateConverter() {
		log.debug(">>> Entering CoordinateConverter()");
        // Prevent instantiation
		log.debug("<<< Exiting CoordinateConverter()");
    }

    /**
     * Converts Cartesian coordinates to Polar coordinates.
     *
     * @param x the x-coordinate in the Cartesian system; must be a finite number
     * @param y the y-coordinate in the Cartesian system; must be a finite number
     * @return an array where the first element is the radius (r) and the second element is the angle (theta) in degrees
     * @throws IllegalArgumentException if x or y is not a finite number
     */
    public static double[] cartesianToPolar(double x, double y) {
		log.debug(">>> Entering cartesianToPolar(x={},y={})", x, y);
        if (!Double.isFinite(x) || !Double.isFinite(y)) {
			log.warn("Throwing IllegalArgumentException from cartesianToPolar(x={},y={})", x, y);
            throw new IllegalArgumentException("x and y must be finite numbers.");
        }
        double r = Math.sqrt(x * x + y * y);
		log.debug("cartesianToPolar(x={},y={}): r → {}", x, y, r);
        double theta = Math.toDegrees(Math.atan2(y, x));
		log.debug("cartesianToPolar(x={},y={}): theta → {}", x, y, theta);
		log.debug("<<< Exiting cartesianToPolar(x={},y={})", x, y);
        return new double[] {r, theta};
    }

    /**
     * Converts Polar coordinates to Cartesian coordinates.
     *
     * @param r the radius in the Polar system; must be non-negative
     * @param thetaDegrees the angle (theta) in degrees in the Polar system; must be a finite number
     * @return an array where the first element is the x-coordinate and the second element is the y-coordinate in the Cartesian system
     * @throws IllegalArgumentException if r is negative or thetaDegrees is not a finite number
     */
    public static double[] polarToCartesian(double r, double thetaDegrees) {
		log.debug(">>> Entering polarToCartesian(r={},thetaDegrees={})", r, thetaDegrees);
        if (r < 0) {
			log.warn("Throwing IllegalArgumentException from polarToCartesian(r={},thetaDegrees={})", r, thetaDegrees);
            throw new IllegalArgumentException("Radius (r) must be non-negative.");
        }
        if (!Double.isFinite(thetaDegrees)) {
            throw new IllegalArgumentException("Theta (angle) must be a finite number.");
        }
        double theta = Math.toRadians(thetaDegrees);
		log.debug("polarToCartesian(r={},thetaDegrees={}): theta → {}", r, thetaDegrees, theta);
        double x = r * Math.cos(theta);
		log.debug("polarToCartesian(r={},thetaDegrees={}): x → {}", r, thetaDegrees, x);
        double y = r * Math.sin(theta);
		log.debug("polarToCartesian(r={},thetaDegrees={}): y → {}", r, thetaDegrees, y);
		log.debug("<<< Exiting polarToCartesian(r={},thetaDegrees={})", r, thetaDegrees);
        return new double[] {x, y};
    }
}
