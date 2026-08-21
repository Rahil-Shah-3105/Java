package com.thealgorithms.matrix;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class to check whether a matrix is stochastic.
 * A matrix is stochastic if all its elements are non-negative
 * and the sum of each row or column is equal to 1.
 *Reference: https://en.wikipedia.org/wiki/Stochastic_matrix
 */
public final class StochasticMatrix {
private static final Logger log = LoggerFactory.getLogger(StochasticMatrix.class);

    private static final double TOLERANCE = 1e-9;

    private StochasticMatrix() {
		log.debug(">>> Entering StochasticMatrix()");
        // Utility class
		log.debug("<<< Exiting StochasticMatrix()");
    }
    /**
     * Checks if a matrix is row-stochastic.
     *
     * @param matrix the matrix to check
     * @return true if the matrix is row-stochastic
     * @throws IllegalArgumentException if matrix is null or empty
     */
    public static boolean isRowStochastic(double[][] matrix) {
		log.debug(">>> Entering isRowStochastic(matrix={})", matrix);
        validateMatrix(matrix);

        for (double[] row : matrix) {
            double sum = 0.0;
            for (double value : row) {
                if (value < 0) {
                    return false;
                }
                sum += value;
            }
            if (Math.abs(sum - 1.0) > TOLERANCE) {
                return false;
            }
        }
		log.debug("<<< Exiting isRowStochastic(matrix={})", matrix);
        return true;
    }

    /**
     * Checks if a matrix is column-stochastic.
     *
     * @param matrix the matrix to check
     * @return true if the matrix is column-stochastic
     * @throws IllegalArgumentException if matrix is null or empty
     */
    public static boolean isColumnStochastic(double[][] matrix) {
		log.debug(">>> Entering isColumnStochastic(matrix={})", matrix);
        validateMatrix(matrix);

        int rows = matrix.length;
        int cols = matrix[0].length;

        for (int j = 0; j < cols; j++) {
            double sum = 0.0;
            for (int i = 0; i < rows; i++) {
                if (matrix[i][j] < 0) {
                    return false;
                }
                sum += matrix[i][j];
            }
            if (Math.abs(sum - 1.0) > TOLERANCE) {
                return false;
            }
        }
		log.debug("<<< Exiting isColumnStochastic(matrix={})", matrix);
        return true;
    }

    private static void validateMatrix(double[][] matrix) {
		log.debug(">>> Entering validateMatrix(matrix={})", matrix);
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
			log.warn("Throwing IllegalArgumentException from validateMatrix(matrix={})", matrix);
		log.debug("<<< Exiting validateMatrix(matrix={})", matrix);
            throw new IllegalArgumentException("Matrix must not be null or empty");
        }
    }
}
