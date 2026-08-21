package com.thealgorithms.dynamicprogramming;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Java program for Boundary fill algorithm.
 * @author Akshay Dubey (https://github.com/itsAkshayDubey)
 */
public final class BoundaryFill {
	private static final Logger log = LoggerFactory.getLogger(BoundaryFill.class);
    private BoundaryFill() {
	log.debug(">>> Entering BoundaryFill()");
    }

    /**
     * Get the color at the given co-odrinates of a 2D image
     *
     * @param image The image to be filled
     * @param xCoordinate The x coordinate of which color is to be obtained
     * @param yCoordinate The y coordinate of which color is to be obtained
     */
    public static int getPixel(int[][] image, int xCoordinate, int yCoordinate) {
		log.debug(">>> Entering getPixel(image={},xCoordinate={},yCoordinate={})", image, xCoordinate, yCoordinate);
		log.debug("<<< Exiting getPixel(image={},xCoordinate={},yCoordinate={})", image, xCoordinate, yCoordinate);
        return image[xCoordinate][yCoordinate];
    }

    /**
     * Put the color at the given co-odrinates of a 2D image
     *
     * @param image The image to be filed
     * @param xCoordinate The x coordinate at which color is to be filled
     * @param yCoordinate The y coordinate at which color is to be filled
     */
    public static void putPixel(int[][] image, int xCoordinate, int yCoordinate, int newColor) {
		log.debug(">>> Entering putPixel(image={},xCoordinate={},yCoordinate={},newColor={})", image, xCoordinate, yCoordinate, newColor);
        image[xCoordinate][yCoordinate] = newColor;
		log.debug("<<< Exiting putPixel(image={},xCoordinate={},yCoordinate={},newColor={})", image, xCoordinate, yCoordinate, newColor);
    }

    /**
     * Fill the 2D image with new color
     *
     * @param image The image to be filed
     * @param xCoordinate The x coordinate at which color is to be filled
     * @param yCoordinate The y coordinate at which color is to be filled
     * @param newColor The new color which to be filled in the image
     * @param boundaryColor The old color which is to be replaced in the image
     */
    public static void boundaryFill(int[][] image, int xCoordinate, int yCoordinate, int newColor, int boundaryColor) {
		log.debug(">>> Entering boundaryFill(image={},xCoordinate={},yCoordinate={},newColor={},boundaryColor={})", image, xCoordinate, yCoordinate, newColor, boundaryColor);
        if (xCoordinate >= 0 && yCoordinate >= 0 && getPixel(image, xCoordinate, yCoordinate) != newColor && getPixel(image, xCoordinate, yCoordinate) != boundaryColor) {
            putPixel(image, xCoordinate, yCoordinate, newColor);
            boundaryFill(image, xCoordinate + 1, yCoordinate, newColor, boundaryColor);
            boundaryFill(image, xCoordinate - 1, yCoordinate, newColor, boundaryColor);
            boundaryFill(image, xCoordinate, yCoordinate + 1, newColor, boundaryColor);
            boundaryFill(image, xCoordinate, yCoordinate - 1, newColor, boundaryColor);
            boundaryFill(image, xCoordinate + 1, yCoordinate - 1, newColor, boundaryColor);
            boundaryFill(image, xCoordinate - 1, yCoordinate + 1, newColor, boundaryColor);
            boundaryFill(image, xCoordinate + 1, yCoordinate + 1, newColor, boundaryColor);
            boundaryFill(image, xCoordinate - 1, yCoordinate - 1, newColor, boundaryColor);
		log.debug("<<< Exiting boundaryFill(image={},xCoordinate={},yCoordinate={},newColor={},boundaryColor={})", image, xCoordinate, yCoordinate, newColor, boundaryColor);
        }
    }
}
