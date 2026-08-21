package com.thealgorithms.geometry;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code DDALine} class implements the Digital Differential Analyzer (DDA)
 * line drawing algorithm. It computes points along a line between two given
 * endpoints using floating-point arithmetic.
 *
 * The algorithm is straightforward but less efficient compared to
 * Bresenham’s line algorithm, since it relies on floating-point operations.
 *
 * For more information, please visit {@link https://en.wikipedia.org/wiki/Digital_differential_analyzer_(graphics_algorithm)}
 */
public final class DDALine {
private static final Logger log = LoggerFactory.getLogger(DDALine.class);

    private DDALine() {
		log.debug(">>> Entering DDALine()");
        // Prevent instantiation
		log.debug("<<< Exiting DDALine()");
    }

    /**
     * Finds the list of points forming a line between two endpoints using DDA.
     *
     * @param x0 the x-coordinate of the starting point
     * @param y0 the y-coordinate of the starting point
     * @param x1 the x-coordinate of the ending point
     * @param y1 the y-coordinate of the ending point
     * @return an unmodifiable {@code List<Point>} containing all points on the line
     */
    public static List<Point> findLine(int x0, int y0, int x1, int y1) {
		log.debug(">>> Entering findLine(x0={},y0={},x1={},y1={})", x0, y0, x1, y1);
        int dx = x1 - x0;
        int dy = y1 - y0;

        int steps = Math.max(Math.abs(dx), Math.abs(dy)); // number of steps
		log.debug("findLine(x0={},y0={},x1={},y1={}): steps → {}", x0, y0, x1, y1, steps);

        double xIncrement = dx / (double) steps;
		log.debug("findLine(x0={},y0={},x1={},y1={}): xIncrement → {}", x0, y0, x1, y1, xIncrement);
        double yIncrement = dy / (double) steps;
		log.debug("findLine(x0={},y0={},x1={},y1={}): yIncrement → {}", x0, y0, x1, y1, yIncrement);

        double x = x0;
        double y = y0;

        List<Point> line = new ArrayList<>(steps + 1);
		log.debug("findLine(x0={},y0={},x1={},y1={}): line → {}", x0, y0, x1, y1, line);

        for (int i = 0; i <= steps; i++) {
            line.add(new Point((int) Math.round(x), (int) Math.round(y)));
            x += xIncrement;
            y += yIncrement;
        }

		log.debug("<<< Exiting findLine(x0={},y0={},x1={},y1={})", x0, y0, x1, y1);
        return line;
    }
}
