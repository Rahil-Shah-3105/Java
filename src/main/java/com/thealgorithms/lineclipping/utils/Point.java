package com.thealgorithms.lineclipping.utils;

import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author moksedursohan
 * @since 10/4/24
 */
public class Point {
private static final Logger log = LoggerFactory.getLogger(Point.class);

    public double x;
    public double y;

    public Point() {
	log.debug(">>> Entering Point()");
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
		log.debug(">>> Entering equals(o={})", o);
        if (this == o) {
            return true;
        }
        if (!(o instanceof Point point)) {
		log.debug("<<< Exiting equals(o={})", o);
            return false;
        }

        return Double.compare(x, point.x) == 0 && Double.compare(y, point.y) == 0;
    }

    @Override
    public int hashCode() {
		log.debug(">>> Entering hashCode()");
		log.debug("<<< Exiting hashCode()");
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
		log.debug("<<< Exiting toString()");
        return "(" + x + ", " + y + ")";
    }
}
