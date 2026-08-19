package com.thealgorithms.lineclipping;

import com.thealgorithms.lineclipping.utils.Line;
import com.thealgorithms.lineclipping.utils.Point;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author shikarisohan
 * @since 10/4/24
 * Cohen-Sutherland Line Clipping Algorithm
 *
 * This algorithm is used to clip a line segment to a rectangular window.
 * It assigns a region code to each endpoint of the line segment, and
 * then efficiently determines whether the line segment is fully inside,
 * fully outside, or partially inside the window.
 *
 * Reference:
 * https://en.wikipedia.org/wiki/Cohen%E2%80%93Sutherland_algorithm
 *
 * Clipping window boundaries are defined as (xMin, yMin) and (xMax, yMax).
 * The algorithm computes the clipped line segment if it's partially or
 * fully inside the clipping window.
 */
public class CohenSutherland {
private static final Logger log = LoggerFactory.getLogger(CohenSutherland.class);

    // Region codes for the 9 regions
    private static final int INSIDE = 0; // 0000
    private static final int LEFT = 1; // 0001
    private static final int RIGHT = 2; // 0010
    private static final int BOTTOM = 4; // 0100
    private static final int TOP = 8; // 1000

    // Define the clipping window
    double xMin;
    double yMin;
    double xMax;
    double yMax;

    public CohenSutherland(double xMin, double yMin, double xMax, double yMax) {
		log.debug(">>> Entering CohenSutherland(xMin={},yMin={},xMax={},yMax={})", xMin, yMin, xMax, yMax);
        this.xMin = xMin;
		log.debug("CohenSutherland(xMin={},yMin={},xMax={},yMax={}): this.xMin → {}", xMin, yMin, xMax, yMax, this.xMin);
        this.yMin = yMin;
        this.xMax = xMax;
        this.yMax = yMax;
		log.debug("<<< Exiting CohenSutherland(xMin={},yMin={},xMax={},yMax={})", xMin, yMin, xMax, yMax);
    }

    // Compute the region code for a point (x, y)
    private int computeCode(double x, double y) {
		log.debug(">>> Entering computeCode(x={},y={})", x, y);
        int code = INSIDE;

        if (x < xMin) // to the left of rectangle
        {
            code |= LEFT;
        } else if (x > xMax) // to the right of rectangle
        {
            code |= RIGHT;
        }
        if (y < yMin) // below the rectangle
        {
            code |= BOTTOM;
        } else if (y > yMax) // above the rectangle
        {
            code |= TOP;
        }

		log.debug("<<< Exiting computeCode(x={},y={})", x, y);
        return code;
    }

    // Cohen-Sutherland algorithm to return the clipped line
    public Line cohenSutherlandClip(Line line) {
		log.debug(">>> Entering cohenSutherlandClip(line={})", line);
        double x1 = line.start.x;
        double y1 = line.start.y;
		log.debug("cohenSutherlandClip(line={}): y1 → {}", line, y1);
        double x2 = line.end.x;
		log.debug("cohenSutherlandClip(line={}): x2 → {}", line, x2);
        double y2 = line.end.y;
		log.debug("cohenSutherlandClip(line={}): y2 → {}", line, y2);
		log.debug("cohenSutherlandClip(line={}): x1 → {}", line, x1);

        int code1 = computeCode(x1, y1);
		log.debug("cohenSutherlandClip(line={}): code1 → {}", line, code1);
        int code2 = computeCode(x2, y2);
		log.debug("cohenSutherlandClip(line={}): code2 → {}", line, code2);
        boolean accept = false;
		log.debug("cohenSutherlandClip(line={}): accept → {}", line, accept);

        while (true) {
            if ((code1 == 0) && (code2 == 0)) {
                // Both points are inside the rectangle
                accept = true;
                break;
            } else if ((code1 & code2) != 0) {
                // Both points are outside the rectangle in the same region
                break;
            } else {
                // Some segment of the line is inside the rectangle
                double x = 0;
				log.debug("cohenSutherlandClip(line={}): x → {}", line, x);
                double y = 0;
				log.debug("cohenSutherlandClip(line={}): y → {}", line, y);

                // Pick an endpoint that is outside the rectangle
                int codeOut = (code1 != 0) ? code1 : code2;
				log.debug("cohenSutherlandClip(line={}): codeOut → {}", line, codeOut);

                // Find the intersection point using the line equation
                if ((codeOut & TOP) != 0) {
                    // Point is above the rectangle
                    x = x1 + (x2 - x1) * (yMax - y1) / (y2 - y1);
                    y = yMax;
                } else if ((codeOut & BOTTOM) != 0) {
                    // Point is below the rectangle
                    x = x1 + (x2 - x1) * (yMin - y1) / (y2 - y1);
                    y = yMin;
                } else if ((codeOut & RIGHT) != 0) {
                    // Point is to the right of the rectangle
                    y = y1 + (y2 - y1) * (xMax - x1) / (x2 - x1);
                    x = xMax;
                } else if ((codeOut & LEFT) != 0) {
                    // Point is to the left of the rectangle
                    y = y1 + (y2 - y1) * (xMin - x1) / (x2 - x1);
                    x = xMin;
                }

                // Replace the point outside the rectangle with the intersection point
                if (codeOut == code1) {
                    x1 = x;
                    y1 = y;
                    code1 = computeCode(x1, y1);
                } else {
                    x2 = x;
                    y2 = y;
                    code2 = computeCode(x2, y2);
                }
            }
        }

        if (accept) {
            return new Line(new Point(x1, y1), new Point(x2, y2));
        } else {

			log.debug("<<< Exiting cohenSutherlandClip(line={})", line);
            return null; // The line is fully rejected
        }
    }
}
