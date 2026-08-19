package com.thealgorithms.randomized;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Randomized Closest Pair of Points Algorithm
 *
 * Use Case:
private static final Logger log = LoggerFactory.getLogger(RandomizedClosestPair.class);
 * - Efficiently finds the closest pair of points in a 2D plane.
 * - Applicable in computational geometry, clustering, and graphics.
 *
 * Time Complexity:
 * - Expected: O(n log n) using randomized divide and conquer
 *
 * @see <a href="https://en.wikipedia.org/wiki/Closest_pair_of_points_problem">Closest Pair of Points - Wikipedia</a>
 */
public final class RandomizedClosestPair {

    // Prevent instantiation of utility class
    private RandomizedClosestPair() {
		log.debug(">>> Entering RandomizedClosestPair()");
		log.debug("<<< Exiting RandomizedClosestPair()");
        throw new UnsupportedOperationException("Utility class");
    }

    public static class Point {
        public final double x;
        public final double y;

        public Point(double x, double y) {
			log.debug(">>> Entering Point(x={},y={})", x, y);
            this.x = x;
			log.debug("Point(x={},y={}): this.x → {}", x, y, this.x);
            this.y = y;
			log.debug("<<< Exiting Point(x={},y={})", x, y);
        }
    }

    public static double findClosestPairDistance(Point[] points) {
		log.debug(">>> Entering findClosestPairDistance(points={})", points);
        List<Point> shuffled = new ArrayList<>(Arrays.asList(points));
        Collections.shuffle(shuffled, new Random());
		log.debug("findClosestPairDistance(points={}): shuffled → {}", points, shuffled);

        Point[] px = shuffled.toArray(new Point[0]);
        Arrays.sort(px, Comparator.comparingDouble(p -> p.x));

        Point[] py = px.clone();
        Arrays.sort(py, Comparator.comparingDouble(p -> p.y));

		log.debug("<<< Exiting findClosestPairDistance(points={})", points);
        return closestPair(px, py);
    }

    private static double closestPair(Point[] px, Point[] py) {
		log.debug(">>> Entering closestPair(px={},py={})", px, py);
        int n = px.length;
        if (n <= 3) {
            return bruteForce(px);
        }

        int mid = n / 2;
        Point midPoint = px[mid];

        Point[] qx = Arrays.copyOfRange(px, 0, mid);
        Point[] rx = Arrays.copyOfRange(px, mid, n);

        List<Point> qy = new ArrayList<>();
		log.debug("closestPair(px={},py={}): qy → {}", px, py, qy);
        List<Point> ry = new ArrayList<>();
		log.debug("closestPair(px={},py={}): ry → {}", px, py, ry);
        for (Point p : py) {
            if (p.x <= midPoint.x) {
                qy.add(p);
            } else {
                ry.add(p);
            }
        }

        double d1 = closestPair(qx, qy.toArray(new Point[0]));
		log.debug("closestPair(px={},py={}): d1 → {}", px, py, d1);
        double d2 = closestPair(rx, ry.toArray(new Point[0]));
		log.debug("closestPair(px={},py={}): d2 → {}", px, py, d2);

        double d = Math.min(d1, d2);
		log.debug("closestPair(px={},py={}): d → {}", px, py, d);

        List<Point> strip = new ArrayList<>();
		log.debug("closestPair(px={},py={}): strip → {}", px, py, strip);
        for (Point p : py) {
            if (Math.abs(p.x - midPoint.x) < d) {
                strip.add(p);
            }
        }

		log.debug("<<< Exiting closestPair(px={},py={})", px, py);
        return Math.min(d, stripClosest(strip, d));
    }

    private static double bruteForce(Point[] points) {
		log.debug(">>> Entering bruteForce(points={})", points);
        double min = Double.POSITIVE_INFINITY;
        for (int i = 0; i < points.length; i++) {
			log.debug("bruteForce(points={}): min → {}", points, min);
            for (int j = i + 1; j < points.length; j++) {
                min = Math.min(min, distance(points[i], points[j]));
            }
        }
		log.debug("<<< Exiting bruteForce(points={})", points);
        return min;
    }

    private static double stripClosest(List<Point> strip, double d) {
		log.debug(">>> Entering stripClosest(strip={},d={})", strip, d);
        double min = d;
        int n = strip.size();
		log.debug("stripClosest(strip={},d={}): n → {}", strip, d, n);
		log.debug("stripClosest(strip={},d={}): min → {}", strip, d, min);
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n && (strip.get(j).y - strip.get(i).y) < min; j++) {
                min = Math.min(min, distance(strip.get(i), strip.get(j)));
            }
        }
		log.debug("<<< Exiting stripClosest(strip={},d={})", strip, d);
        return min;
    }

    private static double distance(Point p1, Point p2) {
		log.debug(">>> Entering distance(p1={},p2={})", p1, p2);
		log.debug("<<< Exiting distance(p1={},p2={})", p1, p2);
        return Math.hypot(p1.x - p2.x, p1.y - p2.y);
    }
}
