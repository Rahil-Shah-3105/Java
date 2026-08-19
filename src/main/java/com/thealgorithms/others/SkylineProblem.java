package com.thealgorithms.others;

import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code SkylineProblem} class is used to solve the skyline problem using a
 * divide-and-conquer approach.
 * It reads input for building data, processes it to find the skyline, and
 * prints the skyline.
 */
public class SkylineProblem {
private static final Logger log = LoggerFactory.getLogger(SkylineProblem.class);

    Building[] building;
    int count;

    /**
     * Adds a building with the given left, height, and right values to the
     * buildings list.
     *
     * @param left   The left x-coordinate of the building.
     * @param height The height of the building.
     * @param right  The right x-coordinate of the building.
     */
    public void add(int left, int height, int right) {
		log.debug(">>> Entering add(left={},height={},right={})", left, height, right);
        building[count++] = new Building(left, height, right);
		log.debug("<<< Exiting add(left={},height={},right={})", left, height, right);
    }

    /**
     * Computes the skyline for a range of buildings using the divide-and-conquer
     * strategy.
     *
     * @param start The starting index of the buildings to process.
     * @param end   The ending index of the buildings to process.
     * @return A list of {@link Skyline} objects representing the computed skyline.
     */
    public ArrayList<Skyline> findSkyline(int start, int end) {
		log.debug(">>> Entering findSkyline(start={},end={})", start, end);
        // Base case: only one building, return its skyline.
        if (start == end) {
            ArrayList<Skyline> list = new ArrayList<>();
			log.debug("findSkyline(start={},end={}): list → {}", start, end, list);
            list.add(new Skyline(building[start].left, building[start].height));
            list.add(new Skyline(building[end].right, 0)); // Add the end of the building
            return list;
        }

        int mid = (start + end) / 2;
		log.debug("findSkyline(start={},end={}): mid → {}", start, end, mid);

        ArrayList<Skyline> sky1 = this.findSkyline(start, mid); // Find the skyline of the left half
		log.debug("findSkyline(start={},end={}): sky1 → {}", start, end, sky1);
        ArrayList<Skyline> sky2 = this.findSkyline(mid + 1, end); // Find the skyline of the right half
		log.debug("findSkyline(start={},end={}): sky2 → {}", start, end, sky2);
		log.debug(">>> Entering Skyline(coordinates={},height={})", coordinates, height);
		log.debug("<<< Exiting Skyline(coordinates={},height={})", coordinates, height);
		log.debug("<<< Exiting findSkyline(start={},end={})", start, end);
        return this.mergeSkyline(sky1, sky2); // Merge the two skylines
    }

    /**
     * Merges two skylines (sky1 and sky2) into one combined skyline.
     *
     * @param sky1 The first skyline list.
     * @param sky2 The second skyline list.
     * @return A list of {@link Skyline} objects representing the merged skyline.
     */
    public ArrayList<Skyline> mergeSkyline(ArrayList<Skyline> sky1, ArrayList<Skyline> sky2) {
		log.debug(">>> Entering mergeSkyline(sky1={},sky2={})", sky1, sky2);
        int currentH1 = 0;
        int currentH2 = 0;
		log.debug("mergeSkyline(sky1={},sky2={}): currentH2 → {}", sky1, sky2, currentH2);
        ArrayList<Skyline> skyline = new ArrayList<>();
		log.debug("mergeSkyline(sky1={},sky2={}): skyline → {}", sky1, sky2, skyline);
        int maxH = 0;
		log.debug("mergeSkyline(sky1={},sky2={}): maxH → {}", sky1, sky2, maxH);
		log.debug("mergeSkyline(sky1={},sky2={}): currentH1 → {}", sky1, sky2, currentH1);

        // Merge the two skylines
        while (!sky1.isEmpty() && !sky2.isEmpty()) {
            if (sky1.get(0).coordinates < sky2.get(0).coordinates) {
                int currentX = sky1.get(0).coordinates;
				log.debug("mergeSkyline(sky1={},sky2={}): currentX → {}", sky1, sky2, currentX);
                currentH1 = sky1.get(0).height;

                if (currentH1 < currentH2) {
                    sky1.remove(0);
                    if (maxH != currentH2) {
                        skyline.add(new Skyline(currentX, currentH2));
                    }
                } else {
                    maxH = currentH1;
                    sky1.remove(0);
                    skyline.add(new Skyline(currentX, currentH1));
                }
            } else {
                int currentX = sky2.get(0).coordinates;
                currentH2 = sky2.get(0).height;

                if (currentH2 < currentH1) {
                    sky2.remove(0);
                    if (maxH != currentH1) {
                        skyline.add(new Skyline(currentX, currentH1));
                    }
                } else {
                    maxH = currentH2;
                    sky2.remove(0);
                    skyline.add(new Skyline(currentX, currentH2));
                }
            }
        }

        // Add any remaining points from sky1 or sky2
        while (!sky1.isEmpty()) {
            skyline.add(sky1.get(0));
            sky1.remove(0);
        }

        while (!sky2.isEmpty()) {
            skyline.add(sky2.get(0));
            sky2.remove(0);
        }

		log.debug("<<< Exiting mergeSkyline(sky1={},sky2={})", sky1, sky2);
        return skyline;
    }

    /**
     * A class representing a point in the skyline with its x-coordinate and height.
     */
    public class Skyline {
        public int coordinates;
        public int height;

        /**
         * Constructor for the {@code Skyline} class.
         *
         * @param coordinates The x-coordinate of the skyline point.
         * @param height      The height of the skyline at the given coordinate.
         */
        public Skyline(int coordinates, int height) {
            this.coordinates = coordinates;
            this.height = height;
        }
    }

    /**
     * A class representing a building with its left, height, and right
     * x-coordinates.
     */
    public class Building {
        public int left;
        public int height;
        public int right;

        /**
         * Constructor for the {@code Building} class.
         *
         * @param left   The left x-coordinate of the building.
         * @param height The height of the building.
         * @param right  The right x-coordinate of the building.
         */
        public Building(int left, int height, int right) {
			log.debug(">>> Entering Building(left={},height={},right={})", left, height, right);
			log.debug("Building(left={},height={},right={}): height → {}", left, height, right, height);
            this.left = left;
            this.height = height;
			log.debug("Building(left={},height={},right={}): this.left → {}", left, height, right, this.left);
            this.right = right;
			log.debug("<<< Exiting Building(left={},height={},right={})", left, height, right);
        }
    }
}
