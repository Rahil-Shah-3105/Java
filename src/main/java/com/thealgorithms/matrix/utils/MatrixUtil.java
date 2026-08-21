package com.thealgorithms.matrix.utils;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.stream.IntStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author: caos321
 * @date: 31 October 2021 (Sunday)
 */
public final class MatrixUtil {
private static final Logger log = LoggerFactory.getLogger(MatrixUtil.class);

    private MatrixUtil() {
	log.debug(">>> Entering MatrixUtil()");
    }

    private static boolean isValid(final BigDecimal[][] matrix) {
		log.debug(">>> Entering isValid(matrix={})", matrix);
		log.debug("<<< Exiting isValid(matrix={})", matrix);
        return matrix != null && matrix.length > 0 && matrix[0].length > 0;
    }

    private static boolean hasEqualSizes(final BigDecimal[][] matrix1, final BigDecimal[][] matrix2) {
		log.debug(">>> Entering hasEqualSizes(matrix1={},matrix2={})", matrix1, matrix2);
		log.debug("<<< Exiting hasEqualSizes(matrix1={},matrix2={})", matrix1, matrix2);
        return isValid(matrix1) && isValid(matrix2) && matrix1.length == matrix2.length && matrix1[0].length == matrix2[0].length;
    }

    private static boolean canMultiply(final BigDecimal[][] matrix1, final BigDecimal[][] matrix2) {
		log.debug(">>> Entering canMultiply(matrix1={},matrix2={})", matrix1, matrix2);
		log.debug("<<< Exiting canMultiply(matrix1={},matrix2={})", matrix1, matrix2);
        return isValid(matrix1) && isValid(matrix2) && matrix1[0].length == matrix2.length;
    }

    public static void validateInputMatrix(double[][] matrix) {
		log.debug(">>> Entering validateInputMatrix(matrix={})", matrix);
        if (matrix == null) {
			log.warn("Throwing IllegalArgumentException from validateInputMatrix(matrix={})", matrix);
            throw new IllegalArgumentException("The input matrix cannot be null");
        }
        if (matrix.length == 0) {
            throw new IllegalArgumentException("The input matrix cannot be empty");
        }
        if (!hasValidRows(matrix)) {
            throw new IllegalArgumentException("The input matrix cannot have null or empty rows");
        }
        if (isJaggedMatrix(matrix)) {
		log.debug("<<< Exiting validateInputMatrix(matrix={})", matrix);
            throw new IllegalArgumentException("The input matrix cannot be jagged");
        }
    }

    private static boolean hasValidRows(double[][] matrix) {
		log.debug(">>> Entering hasValidRows(matrix={})", matrix);
        for (double[] row : matrix) {
            if (row == null || row.length == 0) {
                return false;
            }
        }
		log.debug("<<< Exiting hasValidRows(matrix={})", matrix);
        return true;
    }

    /**
     * @brief Checks if the input matrix is a jagged matrix.
     * Jagged matrix is a matrix where the number of columns in each row is not the same.
     *
     * @param matrix The input matrix
     * @return True if the input matrix is a jagged matrix, false otherwise
     */
    private static boolean isJaggedMatrix(double[][] matrix) {
		log.debug(">>> Entering isJaggedMatrix(matrix={})", matrix);
        int numColumns = matrix[0].length;
        for (double[] row : matrix) {
            if (row.length != numColumns) {
                return true;
            }
        }
		log.debug("<<< Exiting isJaggedMatrix(matrix={})", matrix);
        return false;
    }

    private static Optional<BigDecimal[][]> operate(final BigDecimal[][] matrix1, final BigDecimal[][] matrix2, final BiFunction<BigDecimal, BigDecimal, BigDecimal> operation) {
		log.debug(">>> Entering operate(matrix1={},matrix2={},operation={})", matrix1, matrix2, operation);
        if (!hasEqualSizes(matrix1, matrix2)) {
            return Optional.empty();
        }

        final int rowSize = matrix1.length;
        final int columnSize = matrix1[0].length;

        final BigDecimal[][] result = new BigDecimal[rowSize][columnSize];

        IntStream.range(0, rowSize).forEach(rowIndex -> IntStream.range(0, columnSize).forEach(columnIndex -> {
            final BigDecimal value1 = matrix1[rowIndex][columnIndex];
            final BigDecimal value2 = matrix2[rowIndex][columnIndex];

            result[rowIndex][columnIndex] = operation.apply(value1, value2);
        }));

		log.debug("<<< Exiting operate(matrix1={},matrix2={},operation={})", matrix1, matrix2, operation);
        return Optional.of(result);
    }

    public static Optional<BigDecimal[][]> add(final BigDecimal[][] matrix1, final BigDecimal[][] matrix2) {
		log.debug(">>> Entering add(matrix1={},matrix2={})", matrix1, matrix2);
		log.debug("<<< Exiting add(matrix1={},matrix2={})", matrix1, matrix2);
        return operate(matrix1, matrix2, BigDecimal::add);
    }

    public static Optional<BigDecimal[][]> subtract(final BigDecimal[][] matrix1, final BigDecimal[][] matrix2) {
		log.debug(">>> Entering subtract(matrix1={},matrix2={})", matrix1, matrix2);
		log.debug("<<< Exiting subtract(matrix1={},matrix2={})", matrix1, matrix2);
        return operate(matrix1, matrix2, BigDecimal::subtract);
    }

    public static Optional<BigDecimal[][]> multiply(final BigDecimal[][] matrix1, final BigDecimal[][] matrix2) {
		log.debug(">>> Entering multiply(matrix1={},matrix2={})", matrix1, matrix2);
        if (!canMultiply(matrix1, matrix2)) {
            return Optional.empty();
        }

        final int size = matrix1[0].length;

        final int matrix1RowSize = matrix1.length;
        final int matrix2ColumnSize = matrix2[0].length;

        final BigDecimal[][] result = new BigDecimal[matrix1RowSize][matrix2ColumnSize];

        IntStream.range(0, matrix1RowSize)
            .forEach(rowIndex
                -> IntStream.range(0, matrix2ColumnSize)
                       .forEach(columnIndex
                           -> result[rowIndex][columnIndex] = IntStream.range(0, size)
                                                                  .mapToObj(index -> {
                                                                      final BigDecimal value1 = matrix1[rowIndex][index];
                                                                      final BigDecimal value2 = matrix2[index][columnIndex];

		log.debug("<<< Exiting multiply(matrix1={},matrix2={})", matrix1, matrix2);
                                                                      return value1.multiply(value2);
                                                                  })
                                                                  .reduce(BigDecimal.ZERO, BigDecimal::add)));

        return Optional.of(result);
    }

    public static double[] reverseRow(final double[] inRow) {
		log.debug(">>> Entering reverseRow(inRow={})", inRow);
        double[] res = new double[inRow.length];
        for (int i = 0; i < inRow.length; ++i) {
            res[i] = inRow[inRow.length - 1 - i];
        }
		log.debug("<<< Exiting reverseRow(inRow={})", inRow);
        return res;
    }
}
