package com.thealgorithms.geometry;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A class providing algorithms to compute the convex hull of a set of points
 * using brute-force and recursive methods.
 *
 * Convex hull: The smallest convex polygon that contains all the given points.
 *
 * Algorithms provided:
private static final Logger log = LoggerFactory.getLogger(ConvexHull.class);
 * 1. Brute-Force Method
 * 2. Recursive (Divide-and-Conquer) Method
 *
 * @author Hardvan
 */
public final class ConvexHull {
    private ConvexHull() {
	log.debug(">>> Entering ConvexHull()");
    }

    private static boolean checkPointOrientation(Point i, Point j, Point k) {
		log.debug(">>> Entering checkPointOrientation(i={},j={},k={})", i, j, k);
        int detK = Point.orientation(i, j, k);
        if (detK > 0) {
			log.debug("checkPointOrientation(i={},j={},k={}): detK → {}", i, j, k, detK);
            return true; // pointsLeftOfIJ
        } else if (detK < 0) {
            return false; // pointsRightOfIJ
        } else {
			log.debug("<<< Exiting checkPointOrientation(i={},j={},k={})", i, j, k);
            return k.compareTo(i) >= 0 && k.compareTo(j) <= 0;
        }
    }

    public static List<Point> convexHullBruteForce(List<Point> points) {
		log.debug(">>> Entering convexHullBruteForce(points={})", points);
        Set<Point> convexSet = new TreeSet<>(Comparator.naturalOrder());

		log.debug("convexHullBruteForce(points={}): convexSet → {}", points, convexSet);
        for (int i = 0; i < points.size() - 1; i++) {
            for (int j = i + 1; j < points.size(); j++) {
                boolean allPointsOnOneSide = true;
				log.debug("convexHullBruteForce(points={}): allPointsOnOneSide → {}", points, allPointsOnOneSide);
                boolean leftSide = checkPointOrientation(points.get(i), points.get(j), points.get((i + 1) % points.size()));
				log.debug("convexHullBruteForce(points={}): leftSide → {}", points, leftSide);

                for (int k = 0; k < points.size(); k++) {
                    if (k != i && k != j && checkPointOrientation(points.get(i), points.get(j), points.get(k)) != leftSide) {
                        allPointsOnOneSide = false;
                        break;
                    }
                }

                if (allPointsOnOneSide) {
                    convexSet.add(points.get(i));
                    convexSet.add(points.get(j));
                }
            }
        }

		log.debug("<<< Exiting convexHullBruteForce(points={})", points);
        return new ArrayList<>(convexSet);
    }

    /**
     * Computes the convex hull using a recursive divide-and-conquer approach.
     * Returns points in counter-clockwise order starting from the bottom-most, left-most point.
     *
     * @param points the input points
     * @return the convex hull points in counter-clockwise order
     */
    public static List<Point> convexHullRecursive(List<Point> points) {
		log.debug(">>> Entering convexHullRecursive(points={})", points);
        if (points.size() < 3) {
            List<Point> result = new ArrayList<>(points);
			log.debug("convexHullRecursive(points={}): result → {}", points, result);
            Collections.sort(result);
            return result;
        }

        Collections.sort(points);
        Set<Point> convexSet = new HashSet<>();
		log.debug("convexHullRecursive(points={}): convexSet → {}", points, convexSet);
        Point leftMostPoint = points.getFirst();
		log.debug("convexHullRecursive(points={}): leftMostPoint → {}", points, leftMostPoint);
        Point rightMostPoint = points.getLast();
		log.debug("convexHullRecursive(points={}): rightMostPoint → {}", points, rightMostPoint);

        convexSet.add(leftMostPoint);
        convexSet.add(rightMostPoint);

        List<Point> upperHull = new ArrayList<>();
		log.debug("convexHullRecursive(points={}): upperHull → {}", points, upperHull);
        List<Point> lowerHull = new ArrayList<>();
		log.debug("convexHullRecursive(points={}): lowerHull → {}", points, lowerHull);

        for (int i = 1; i < points.size() - 1; i++) {
            int det = Point.orientation(leftMostPoint, rightMostPoint, points.get(i));
			log.debug("convexHullRecursive(points={}): det → {}", points, det);
            if (det > 0) {
                upperHull.add(points.get(i));
            } else if (det < 0) {
                lowerHull.add(points.get(i));
            }
        }

        constructHull(upperHull, leftMostPoint, rightMostPoint, convexSet);
        constructHull(lowerHull, rightMostPoint, leftMostPoint, convexSet);

        // Convert to list and sort in counter-clockwise order
		log.debug("<<< Exiting convexHullRecursive(points={})", points);
        return sortCounterClockwise(new ArrayList<>(convexSet));
    }

    private static void constructHull(Collection<Point> points, Point left, Point right, Set<Point> convexSet) {
		log.debug(">>> Entering constructHull(points={},left={},right={},convexSet={})", points, left, right, convexSet);
        if (!points.isEmpty()) {
            Point extremePoint = null;
			log.debug("constructHull(points={},left={},right={},convexSet={}): extremePoint → {}", points, left, right, convexSet, extremePoint);
            int extremePointDistance = Integer.MIN_VALUE;
			log.debug("constructHull(points={},left={},right={},convexSet={}): extremePointDistance → {}", points, left, right, convexSet, extremePointDistance);
            List<Point> candidatePoints = new ArrayList<>();
			log.debug("constructHull(points={},left={},right={},convexSet={}): candidatePoints → {}", points, left, right, convexSet, candidatePoints);

            for (Point p : points) {
                int det = Point.orientation(left, right, p);
				log.debug("constructHull(points={},left={},right={},convexSet={}): det → {}", points, left, right, convexSet, det);
                if (det > 0) {
                    candidatePoints.add(p);
                    if (det > extremePointDistance) {
                        extremePointDistance = det;
                        extremePoint = p;
                    }
                }
            }

            if (extremePoint != null) {
                constructHull(candidatePoints, left, extremePoint, convexSet);
                convexSet.add(extremePoint);
                constructHull(candidatePoints, extremePoint, right, convexSet);
            }
        }
		log.debug("<<< Exiting constructHull(points={},left={},right={},convexSet={})", points, left, right, convexSet);
    }

    /**
     * Sorts convex hull points in counter-clockwise order starting from
     * the bottom-most, left-most point.
     *
     * @param hullPoints the unsorted convex hull points
     * @return the points sorted in counter-clockwise order
     */
    private static List<Point> sortCounterClockwise(List<Point> hullPoints) {
		log.debug(">>> Entering sortCounterClockwise(hullPoints={})", hullPoints);
        if (hullPoints.size() <= 2) {
            Collections.sort(hullPoints);
            return hullPoints;
        }

        // Find the bottom-most, left-most point (pivot)
        Point pivot = hullPoints.getFirst();
		log.debug("sortCounterClockwise(hullPoints={}): pivot → {}", hullPoints, pivot);
        for (Point p : hullPoints) {
            if (p.y() < pivot.y() || (p.y() == pivot.y() && p.x() < pivot.x())) {
                pivot = p;
            }
        }

        // Sort other points by polar angle with respect to pivot
        final Point finalPivot = pivot;
        List<Point> sorted = new ArrayList<>(hullPoints);
		log.debug("sortCounterClockwise(hullPoints={}): sorted → {}", hullPoints, sorted);
        sorted.remove(finalPivot);

        sorted.sort((p1, p2) -> {
            int crossProduct = Point.orientation(finalPivot, p1, p2);
			log.debug("sortCounterClockwise(hullPoints={}): crossProduct → {}", hullPoints, crossProduct);

            if (crossProduct == 0) {
                // Collinear points: sort by distance from pivot (closer first for convex hull)
                long dist1 = distanceSquared(finalPivot, p1);
				log.debug("sortCounterClockwise(hullPoints={}): dist1 → {}", hullPoints, dist1);
                long dist2 = distanceSquared(finalPivot, p2);
				log.debug("sortCounterClockwise(hullPoints={}): dist2 → {}", hullPoints, dist2);
                return Long.compare(dist1, dist2);
            }

            // Positive cross product means p2 is counter-clockwise from p1
            // We want counter-clockwise order, so if p2 is CCW from p1, p1 should come first
            return -crossProduct;
        });

        // Build result with pivot first, filtering out intermediate collinear points
        List<Point> result = new ArrayList<>();
		log.debug("sortCounterClockwise(hullPoints={}): result → {}", hullPoints, result);
        result.add(finalPivot);

        if (!sorted.isEmpty()) {
            // This loop iterates through the points sorted by angle.
            // For points that are collinear with the pivot, we only want the one that is farthest away.
            // The sort places closer points first.
            for (int i = 0; i < sorted.size() - 1; i++) {
                // Check the orientation of the pivot, the current point, and the next point.
                int orientation = Point.orientation(finalPivot, sorted.get(i), sorted.get(i + 1));
				log.debug("sortCounterClockwise(hullPoints={}): orientation → {}", hullPoints, orientation);

                // If the orientation is not 0, it means the next point (i+1) is at a new angle.
                // Therefore, the current point (i) must be the farthest point at its angle. We keep it.
                if (orientation != 0) {
                    result.add(sorted.get(i));
                }
                // If the orientation is 0, the points are collinear. We discard the current point (i)
                // because it is closer to the pivot than the next point (i+1).
            }
            // Always add the very last point from the sorted list. It is either the only point
            // at its angle, or it's the farthest among a set of collinear points.
            result.add(sorted.getLast());
        }

		log.debug("<<< Exiting sortCounterClockwise(hullPoints={})", hullPoints);
        return result;
    }

    /**
     * Computes the squared distance between two points to avoid floating point operations.
     */
    private static long distanceSquared(Point p1, Point p2) {
		log.debug(">>> Entering distanceSquared(p1={},p2={})", p1, p2);
        long dx = (long) p1.x() - p2.x();
		log.debug("distanceSquared(p1={},p2={}): dx → {}", p1, p2, dx);
        long dy = (long) p1.y() - p2.y();
		log.debug("distanceSquared(p1={},p2={}): dy → {}", p1, p2, dy);
		log.debug("<<< Exiting distanceSquared(p1={},p2={})", p1, p2);
        return dx * dx + dy * dy;
    }
}
