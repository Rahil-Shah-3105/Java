package com.thealgorithms.maths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation to calculate an estimate of the number π (Pi).
 *
 * We take a random point P with coordinates (x, y) such that 0 ≤ x ≤ 1 and 0 ≤ y ≤ 1.
 * If x² + y² ≤ 1, then the point is inside the quarter disk of radius 1,
 * else the point is outside. We know that the probability of the point being
 * inside the quarter disk is equal to π/4.
 *
 *
 * @author [Yash Rajput](https://github.com/the-yash-rajput)
 */
public final class PiApproximation {
private static final Logger log = LoggerFactory.getLogger(PiApproximation.class);

    private PiApproximation() {
		log.debug(">>> Entering PiApproximation()");
		log.debug("<<< Exiting PiApproximation()");
        throw new AssertionError("No instances.");
    }

    /**
     * Structure representing a point with coordinates (x, y)
     * where 0 ≤ x ≤ 1 and 0 ≤ y ≤ 1.
     */
    static class Point {
        double x;
        double y;

        Point(double x, double y) {
			log.debug(">>> Entering Point(x={},y={})", x, y);
            this.x = x;
			log.debug("Point(x={},y={}): this.x → {}", x, y, this.x);
            this.y = y;
			log.debug("<<< Exiting Point(x={},y={})", x, y);
        }
    }

    /**
     * This function uses the points in a given list (drawn at random)
     * to return an approximation of the number π.
     *
     * @param pts List of points where each point contains x and y coordinates
     * @return An estimate of the number π
     */
    public static double approximatePi(List<Point> pts) {
		log.debug(">>> Entering approximatePi(pts={})", pts);
        double count = 0; // Points in circle

		log.debug("approximatePi(pts={}): count → {}", pts, count);
        for (Point p : pts) {
            if ((p.x * p.x) + (p.y * p.y) <= 1) {
                count++;
            }
        }

		log.debug("<<< Exiting approximatePi(pts={})", pts);
        return 4.0 * count / pts.size();
    }

    /**
     * Generates random points for testing the Pi approximation.
     *
     * @param numPoints Number of random points to generate
     * @return List of random points
     */
    public static List<Point> generateRandomPoints(int numPoints) {
		log.debug(">>> Entering generateRandomPoints(numPoints={})", numPoints);
        List<Point> points = new ArrayList<>();
        Random rand = new Random();
		log.debug("generateRandomPoints(numPoints={}): rand → {}", numPoints, rand);
		log.debug("generateRandomPoints(numPoints={}): points → {}", numPoints, points);

        for (int i = 0; i < numPoints; i++) {
            double x = rand.nextDouble(); // Random value between 0 and 1
			log.debug("generateRandomPoints(numPoints={}): x → {}", numPoints, x);
            double y = rand.nextDouble(); // Random value between 0 and 1
			log.debug("generateRandomPoints(numPoints={}): y → {}", numPoints, y);
            points.add(new Point(x, y));
        }

		log.debug("<<< Exiting generateRandomPoints(numPoints={})", numPoints);
        return points;
    }
}
