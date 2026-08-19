package com.thealgorithms.backtracking;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Java program for Flood fill algorithm.
 * @author Akshay Dubey (<a href="https://github.com/itsAkshayDubey">Git-Akshay Dubey</a>)
 */
public final class FloodFill {
	private static final Logger log = LoggerFactory.getLogger(FloodFill.class);
    private FloodFill() {
	log.debug(">>> Entering FloodFill()");
    }

    /**
     * Get the color at the given coordinates of a 2D image
     *
     * @param image The image to be filled
     * @param x The x coordinate of which color is to be obtained
     * @param y The y coordinate of which color is to be obtained
     */

    public static int getPixel(final int[][] image, final int x, final int y) {
		log.debug(">>> Entering getPixel(image={},x={},y={})", image, x, y);
		log.debug("<<< Exiting getPixel(image={},x={},y={})", image, x, y);
        return image[x][y];
    }

    /**
     * Put the color at the given coordinates of a 2D image
     *
     * @param image The image to be filled
     * @param x The x coordinate at which color is to be filled
     * @param y The y coordinate at which color is to be filled
     */
    public static void putPixel(final int[][] image, final int x, final int y, final int newColor) {
		log.debug(">>> Entering putPixel(image={},x={},y={},newColor={})", image, x, y, newColor);
        image[x][y] = newColor;
		log.debug("<<< Exiting putPixel(image={},x={},y={},newColor={})", image, x, y, newColor);
    }

    /**
     * Fill the 2D image with new color
     *
     * @param image The image to be filled
     * @param x The x coordinate at which color is to be filled
     * @param y The y coordinate at which color is to be filled
     * @param newColor The new color which to be filled in the image
     * @param oldColor The old color which is to be replaced in the image
     */
    public static void floodFill(final int[][] image, final int x, final int y, final int newColor, final int oldColor) {
		log.debug(">>> Entering floodFill(image={},x={},y={},newColor={},oldColor={})", image, x, y, newColor, oldColor);
        if (newColor == oldColor || x < 0 || x >= image.length || y < 0 || y >= image[x].length || getPixel(image, x, y) != oldColor) {
            return;
        }

        putPixel(image, x, y, newColor);

        /* Recursively check for horizontally & vertically adjacent coordinates */
        floodFill(image, x + 1, y, newColor, oldColor);
        floodFill(image, x - 1, y, newColor, oldColor);
        floodFill(image, x, y + 1, newColor, oldColor);
        floodFill(image, x, y - 1, newColor, oldColor);

        /* Recursively check for diagonally adjacent coordinates  */
        floodFill(image, x + 1, y - 1, newColor, oldColor);
        floodFill(image, x - 1, y + 1, newColor, oldColor);
        floodFill(image, x + 1, y + 1, newColor, oldColor);
		log.debug("<<< Exiting floodFill(image={},x={},y={},newColor={},oldColor={})", image, x, y, newColor, oldColor);
        floodFill(image, x - 1, y - 1, newColor, oldColor);
    }
}
