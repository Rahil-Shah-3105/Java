package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* Calculate the volume of various shapes.*/
public final class Volume {
	private static final Logger log = LoggerFactory.getLogger(Volume.class);
    private Volume() {
	log.debug(">>> Entering Volume()");
    }

    /**
     * Calculate the volume of a cube.
     *
     * @param sideLength length of the given cube's sides
     * @return volume of the given cube
     */
    public static double volumeCube(double sideLength) {
		log.debug(">>> Entering volumeCube(sideLength={})", sideLength);
		log.debug("<<< Exiting volumeCube(sideLength={})", sideLength);
        return sideLength * sideLength * sideLength;
    }

    /**
     * Calculate the volume of a cuboid.
     *
     * @param width  width of given cuboid
     * @param height height of given cuboid
     * @param length length of given cuboid
     * @return volume of given cuboid
     */
    public static double volumeCuboid(double width, double height, double length) {
		log.debug(">>> Entering volumeCuboid(width={},height={},length={})", width, height, length);
		log.debug("<<< Exiting volumeCuboid(width={},height={},length={})", width, height, length);
        return width * height * length;
    }

    /**
     * Calculate the volume of a sphere.
     *
     * @param radius radius of given sphere
     * @return volume of given sphere
     */
    public static double volumeSphere(double radius) {
		log.debug(">>> Entering volumeSphere(radius={})", radius);
		log.debug("<<< Exiting volumeSphere(radius={})", radius);
        return (4 * Math.PI * radius * radius * radius) / 3;
    }

    /**
     * Calculate volume of a cylinder
     *
     * @param radius radius of the given cylinder's floor
     * @param height height of the given cylinder
     * @return volume of given cylinder
     */
    public static double volumeCylinder(double radius, double height) {
		log.debug(">>> Entering volumeCylinder(radius={},height={})", radius, height);
		log.debug("<<< Exiting volumeCylinder(radius={},height={})", radius, height);
        return Math.PI * radius * radius * height;
    }

    /**
     * Calculate the volume of a hemisphere.
     *
     * @param radius radius of given hemisphere
     * @return volume of given hemisphere
     */
    public static double volumeHemisphere(double radius) {
		log.debug(">>> Entering volumeHemisphere(radius={})", radius);
		log.debug("<<< Exiting volumeHemisphere(radius={})", radius);
        return (2 * Math.PI * radius * radius * radius) / 3;
    }

    /**
     * Calculate the volume of a cone.
     *
     * @param radius radius of given cone
     * @param height of given cone
     * @return volume of given cone
     */
    public static double volumeCone(double radius, double height) {
		log.debug(">>> Entering volumeCone(radius={},height={})", radius, height);
		log.debug("<<< Exiting volumeCone(radius={},height={})", radius, height);
        return (Math.PI * radius * radius * height) / 3;
    }

    /**
     * Calculate the volume of a prism.
     *
     * @param baseArea  area of the given prism's base
     * @param height of given prism
     * @return volume of given prism
     */
    public static double volumePrism(double baseArea, double height) {
		log.debug(">>> Entering volumePrism(baseArea={},height={})", baseArea, height);
		log.debug("<<< Exiting volumePrism(baseArea={},height={})", baseArea, height);
        return baseArea * height;
    }

    /**
     * Calculate the volume of a pyramid.
     *
     * @param baseArea   of the given pyramid's base
     * @param height of given pyramid
     * @return volume of given pyramid
     */
    public static double volumePyramid(double baseArea, double height) {
		log.debug(">>> Entering volumePyramid(baseArea={},height={})", baseArea, height);
		log.debug("<<< Exiting volumePyramid(baseArea={},height={})", baseArea, height);
        return (baseArea * height) / 3;
    }

    /**
     * Calculate the volume of a frustum of a cone.
     *
     * @param r1 radius of the top of the frustum
     * @param r2 radius of the bottom of the frustum
     * @param height height of the frustum
     * @return volume of the frustum
     */
    public static double volumeFrustumOfCone(double r1, double r2, double height) {
		log.debug(">>> Entering volumeFrustumOfCone(r1={},r2={},height={})", r1, r2, height);
		log.debug("<<< Exiting volumeFrustumOfCone(r1={},r2={},height={})", r1, r2, height);
        return (Math.PI * height / 3) * (r1 * r1 + r2 * r2 + r1 * r2);
    }

    /**
     * Calculate the volume of a frustum of a pyramid.
     *
     * @param upperBaseArea area of the upper base
     * @param lowerBaseArea area of the lower base
     * @param height height of the frustum
     * @return volume of the frustum
     */
    public static double volumeFrustumOfPyramid(double upperBaseArea, double lowerBaseArea, double height) {
		log.debug(">>> Entering volumeFrustumOfPyramid(upperBaseArea={},lowerBaseArea={},height={})", upperBaseArea, lowerBaseArea, height);
		log.debug("<<< Exiting volumeFrustumOfPyramid(upperBaseArea={},lowerBaseArea={},height={})", upperBaseArea, lowerBaseArea, height);
        return (upperBaseArea + lowerBaseArea + Math.sqrt(upperBaseArea * lowerBaseArea)) * height / 3;
    }

    /**
     * Calculate the volume of a torus.
     *
     * @param majorRadius major radius of a torus
     * @param minorRadius minor radius of a torus
     * @return volume of the torus
     */
    public static double volumeTorus(double majorRadius, double minorRadius) {
		log.debug(">>> Entering volumeTorus(majorRadius={},minorRadius={})", majorRadius, minorRadius);
		log.debug("<<< Exiting volumeTorus(majorRadius={},minorRadius={})", majorRadius, minorRadius);
        return 2 * Math.PI * Math.PI * majorRadius * minorRadius * minorRadius;
    }

    /**
     * Calculate the volume of an ellipsoid.
     *
     * @param a first semi-axis of an ellipsoid
     * @param b second semi-axis of an ellipsoid
     * @param c third semi-axis of an ellipsoid
     * @return volume of the ellipsoid
     */
    public static double volumeEllipsoid(double a, double b, double c) {
		log.debug(">>> Entering volumeEllipsoid(a={},b={},c={})", a, b, c);
		log.debug("<<< Exiting volumeEllipsoid(a={},b={},c={})", a, b, c);
        return (4 * Math.PI * a * b * c) / 3;
    }
}
