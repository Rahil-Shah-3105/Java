package com.thealgorithms.lineclipping.utils;

import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author moksedursohan
 * @since 10/4/24
 */
public class Line {
private static final Logger log = LoggerFactory.getLogger(Line.class);

    public Point start;
    public Point end;

    public Line() {
	log.debug(">>> Entering Line()");
    }

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public boolean equals(Object o) {
		log.debug(">>> Entering equals(o={})", o);
        if (this == o) {
            return true;
        }
        if (!(o instanceof Line line)) {
		log.debug("<<< Exiting equals(o={})", o);
            return false;
        }

        return Objects.equals(start, line.start) && Objects.equals(end, line.end);
    }

    @Override
    public int hashCode() {
		log.debug(">>> Entering hashCode()");
		log.debug("<<< Exiting hashCode()");
        return Objects.hash(start, end);
    }

    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
		log.debug("<<< Exiting toString()");
        return "Line from " + start + " to " + end;
    }
}
