package com.thealgorithms.geometry;

import java.awt.geom.Point2D;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility methods for checking and computing 2D line segment intersections.
 */
public final class LineIntersection {
	private static final Logger log = LoggerFactory.getLogger(LineIntersection.class);
    private LineIntersection() {
	log.debug(">>> Entering LineIntersection()");
    }

    /**
     * Checks whether two line segments intersect.
     *
     * @param p1 first endpoint of segment 1
     * @param p2 second endpoint of segment 1
     * @param q1 first endpoint of segment 2
     * @param q2 second endpoint of segment 2
     * @return true when the segments intersect (including touching endpoints)
     */
    public static boolean intersects(Point p1, Point p2, Point q1, Point q2) {
		log.debug(">>> Entering intersects(p1={},p2={},q1={},q2={})", p1, p2, q1, q2);
        int o1 = orientation(p1, p2, q1);
        int o2 = orientation(p1, p2, q2);
		log.debug("intersects(p1={},p2={},q1={},q2={}): o2 → {}", p1, p2, q1, q2, o2);
        int o3 = orientation(q1, q2, p1);
		log.debug("intersects(p1={},p2={},q1={},q2={}): o3 → {}", p1, p2, q1, q2, o3);
        int o4 = orientation(q1, q2, p2);
		log.debug("intersects(p1={},p2={},q1={},q2={}): o4 → {}", p1, p2, q1, q2, o4);
		log.debug("intersects(p1={},p2={},q1={},q2={}): o1 → {}", p1, p2, q1, q2, o1);

        if (o1 != o2 && o3 != o4) {
            return true;
        }

        if (o1 == 0 && onSegment(p1, q1, p2)) {
			log.debug("<<< Exiting onSegment(a={},b={},c={})", a, b, c);
            return true;
        }
        if (o2 == 0 && onSegment(p1, q2, p2)) {
            return true;
        }
        if (o3 == 0 && onSegment(q1, p1, q2)) {
            return true;
        }
        if (o4 == 0 && onSegment(q1, p2, q2)) {
			log.debug(">>> Entering onSegment(a={},b={},c={})", a, b, c);
		log.debug("<<< Exiting intersects(p1={},p2={},q1={},q2={})", p1, p2, q1, q2);
            return true;
        }

        return false;
    }

    /**
     * Computes the single geometric intersection point between two non-parallel
     * segments when it exists.
     *
     * <p>For parallel/collinear overlap, this method returns {@code Optional.empty()}.
     *
     * @param p1 first endpoint of segment 1
     * @param p2 second endpoint of segment 1
     * @param q1 first endpoint of segment 2
     * @param q2 second endpoint of segment 2
     * @return the intersection point when uniquely defined and on both segments
     */
    public static Optional<Point2D.Double> intersectionPoint(Point p1, Point p2, Point q1, Point q2) {
		log.debug(">>> Entering intersectionPoint(p1={},p2={},q1={},q2={})", p1, p2, q1, q2);
        if (!intersects(p1, p2, q1, q2)) {
            return Optional.empty();
        }

        long x1 = p1.x();
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): x1 → {}", p1, p2, q1, q2, x1);
        long y1 = p1.y();
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): y1 → {}", p1, p2, q1, q2, y1);
        long x2 = p2.x();
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): x2 → {}", p1, p2, q1, q2, x2);
        long y2 = p2.y();
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): y2 → {}", p1, p2, q1, q2, y2);
        long x3 = q1.x();
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): x3 → {}", p1, p2, q1, q2, x3);
        long y3 = q1.y();
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): y3 → {}", p1, p2, q1, q2, y3);
        long x4 = q2.x();
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): x4 → {}", p1, p2, q1, q2, x4);
        long y4 = q2.y();
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): y4 → {}", p1, p2, q1, q2, y4);

        long denominator = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): denominator → {}", p1, p2, q1, q2, denominator);
        if (denominator == 0L) {
            return sharedEndpoint(p1, p2, q1, q2);
        }

        long determinant1 = x1 * y2 - y1 * x2;
        long determinant2 = x3 * y4 - y3 * x4;
        long numeratorX = determinant1 * (x3 - x4) - (x1 - x2) * determinant2;
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): numeratorX → {}", p1, p2, q1, q2, numeratorX);
        long numeratorY = determinant1 * (y3 - y4) - (y1 - y2) * determinant2;
		log.debug("intersectionPoint(p1={},p2={},q1={},q2={}): numeratorY → {}", p1, p2, q1, q2, numeratorY);

		log.debug("<<< Exiting intersectionPoint(p1={},p2={},q1={},q2={})", p1, p2, q1, q2);
        return Optional.of(new Point2D.Double(numeratorX / (double) denominator, numeratorY / (double) denominator));
    }

    private static int orientation(Point a, Point b, Point c) {
		log.debug(">>> Entering orientation(a={},b={},c={})", a, b, c);
        long cross = ((long) b.x() - a.x()) * ((long) c.y() - a.y()) - ((long) b.y() - a.y()) * ((long) c.x() - a.x());
		log.debug("orientation(a={},b={},c={}): cross → {}", a, b, c, cross);
		log.debug("<<< Exiting orientation(a={},b={},c={})", a, b, c);
        return Long.compare(cross, 0L);
    }

    private static Optional<Point2D.Double> sharedEndpoint(Point p1, Point p2, Point q1, Point q2) {
		log.debug(">>> Entering sharedEndpoint(p1={},p2={},q1={},q2={})", p1, p2, q1, q2);
        if (p1.equals(q1) || p1.equals(q2)) {
            return Optional.of(new Point2D.Double(p1.x(), p1.y()));
        }
        if (p2.equals(q1) || p2.equals(q2)) {
		log.debug("<<< Exiting sharedEndpoint(p1={},p2={},q1={},q2={})", p1, p2, q1, q2);
            return Optional.of(new Point2D.Double(p2.x(), p2.y()));
        }
        return Optional.empty();
    }

    private static boolean onSegment(Point a, Point b, Point c) {
		log.debug(">>> Entering onSegment(a={},b={},c={})", a, b, c);
		log.debug("<<< Exiting onSegment(a={},b={},c={})", a, b, c);
        return b.x() >= Math.min(a.x(), c.x()) && b.x() <= Math.max(a.x(), c.x()) && b.y() >= Math.min(a.y(), c.y()) && b.y() <= Math.max(a.y(), c.y());
    }
}
