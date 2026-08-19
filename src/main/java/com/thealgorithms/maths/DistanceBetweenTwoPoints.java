package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Distance Between Two Points in 2D Space.
 *
 * <p>This class provides a method to calculate the Euclidean distance between two points in a
 * two-dimensional plane.
 *
 * <p>Formula: d = sqrt((x2 - x1)^2 + (y2 - y1)^2)
 *
 * <p>Reference: https://en.wikipedia.org/wiki/Euclidean_distance
 */
public final class DistanceBetweenTwoPoints {
private static final Logger log = LoggerFactory.getLogger(DistanceBetweenTwoPoints.class);

    private DistanceBetweenTwoPoints() {
		log.debug(">>> Entering DistanceBetweenTwoPoints()");
        // Utility class; prevent instantiation
		log.debug("<<< Exiting DistanceBetweenTwoPoints()");
    }

    /**
     * Calculate the Euclidean distance between two points.
     *
     * @param x1 x-coordinate of the first point
     * @param y1 y-coordinate of the first point
     * @param x2 x-coordinate of the second point
     * @param y2 y-coordinate of the second point
     * @return Euclidean distance between the two points
     */
    public static double calculate(final double x1, final double y1, final double x2, final double y2) {
		log.debug(">>> Entering calculate(x1={},y1={},x2={},y2={})", x1, y1, x2, y2);
        final double deltaX = x2 - x1;
        final double deltaY = y2 - y1;
		log.debug("<<< Exiting calculate(x1={},y1={},x2={},y2={})", x1, y1, x2, y2);
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }
}
