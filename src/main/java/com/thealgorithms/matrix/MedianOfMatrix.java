package com.thealgorithms.matrix;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Median of Matrix (https://medium.com/@vaibhav.yadav8101/median-in-a-row-wise-sorted-matrix-901737f3e116)
 * Author: Bama Charan Chhandogi (https://github.com/BamaCharanChhandogi)
 */

public final class MedianOfMatrix {
	private static final Logger log = LoggerFactory.getLogger(MedianOfMatrix.class);
    private MedianOfMatrix() {
	log.debug(">>> Entering MedianOfMatrix()");
    }

    public static int median(Iterable<List<Integer>> matrix) {
		log.debug(">>> Entering median(matrix={})", matrix);
        List<Integer> flattened = new ArrayList<>();

		log.debug("median(matrix={}): flattened → {}", matrix, flattened);
        for (List<Integer> row : matrix) {
            if (row != null) {
                flattened.addAll(row);
            }
        }

        if (flattened.isEmpty()) {
			log.warn("Throwing IllegalArgumentException from median(matrix={})", matrix);
            throw new IllegalArgumentException("Matrix must contain at least one element.");
        }

        Collections.sort(flattened);
		log.debug("<<< Exiting median(matrix={})", matrix);
        return flattened.get((flattened.size() - 1) / 2);
    }
}
