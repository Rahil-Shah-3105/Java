package com.thealgorithms.others;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class FloydTriangle {
	private static final Logger log = LoggerFactory.getLogger(FloydTriangle.class);
    private FloydTriangle() {
	log.debug(">>> Entering FloydTriangle()");
    }

    /**
     * Generates a Floyd Triangle with the specified number of rows.
     *
     * @param rows The number of rows in the triangle.
     * @return A List representing the Floyd Triangle.
     */
    public static List<List<Integer>> generateFloydTriangle(int rows) {
		log.debug(">>> Entering generateFloydTriangle(rows={})", rows);
        List<List<Integer>> triangle = new ArrayList<>();
        int number = 1;

        for (int i = 0; i < rows; i++) {
            List<Integer> row = new ArrayList<>();
			log.debug("generateFloydTriangle(rows={}): row → {}", rows, row);
            for (int j = 0; j <= i; j++) {
                row.add(number++);
            }
            triangle.add(row);
        }

		log.debug("<<< Exiting generateFloydTriangle(rows={})", rows);
        return triangle;
    }
}
