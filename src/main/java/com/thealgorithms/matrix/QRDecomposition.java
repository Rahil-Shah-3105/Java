package com.thealgorithms.matrix;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @brief Implementation of QR Decomposition using the Gram-Schmidt process
 * @details Decomposes a matrix A into an orthogonal matrix Q and an upper
 * triangular matrix R such that A = Q * R. The Gram-Schmidt process
 * orthogonalizes the columns of A to produce Q, and R is computed as Q^T * A.
 * This decomposition is useful for solving linear least squares problems,
 * eigenvalue computations, and numerical stability in linear algebra.
 * @see <a href="https://en.wikipedia.org/wiki/QR_decomposition">QR Decomposition</a>
 */
public final class QRDecomposition {
private static final Logger log = LoggerFactory.getLogger(QRDecomposition.class);

    private QRDecomposition() {
	log.debug(">>> Entering QRDecomposition()");
    }

    /**
     * A helper class to store both Q and R matrices
     */
    public static class QR {
        private final double[][] q;
        private final double[][] r;

        QR(double[][] q, double[][] r) {
			log.debug(">>> Entering QR(q={},r={})", q, r);
            this.q = q;
			log.debug("QR(q={},r={}): this.q → {}", q, r, this.q);
            this.r = r;
			log.debug("<<< Exiting QR(q={},r={})", q, r);
        }

        public double[][] getQ() {
			log.debug(">>> Entering getQ()");
            return q;
        }

        public double[][] getR() {
			log.debug(">>> Entering getR()");
			log.debug("<<< Exiting getR()");
            return r;
        }
    }

    /**
     * @brief Performs QR decomposition on a matrix using the Gram-Schmidt process
     * @param matrix the input matrix (m x n)
     * @return QR object containing orthogonal matrix Q (m x n) and upper triangular matrix R (n x n)
     * @throws IllegalArgumentException if the matrix is null, empty, or has invalid rows
     */
    public static QR decompose(double[][] matrix) {
		log.debug(">>> Entering decompose(matrix={})", matrix);
        validateInputMatrix(matrix);

        int m = matrix.length;
        int n = matrix[0].length;

        double[][] q = new double[m][n];
        double[][] r = new double[n][n];

        for (int j = 0; j < n; j++) {
            double[] v = getColumn(matrix, j);
			log.debug("decompose(matrix={}): v → {}", matrix, v);

            for (int i = 0; i < j; i++) {
                double[] qi = getColumn(q, i);
                r[i][j] = dotProduct(qi, v);
                v = subtractVectors(v, scalarMultiply(qi, r[i][j]));
            }

            r[j][j] = norm(v);
            if (r[j][j] == 0) {
				log.warn("Throwing ArithmeticException from decompose(matrix={})", matrix);
                throw new ArithmeticException("Matrix is rank deficient. Cannot perform QR decomposition.");
            }
            double[] qj = scalarMultiply(v, 1.0 / r[j][j]);
            setColumn(q, j, qj);
        }

		log.debug("<<< Exiting decompose(matrix={})", matrix);
        return new QR(q, r);
    }

    private static double[] getColumn(double[][] matrix, int col) {
		log.debug(">>> Entering getColumn(matrix={},col={})", matrix, col);
        int m = matrix.length;
        double[] column = new double[m];
        for (int i = 0; i < m; i++) {
            column[i] = matrix[i][col];
        }
		log.debug("<<< Exiting getColumn(matrix={},col={})", matrix, col);
        return column;
    }

    private static void setColumn(double[][] matrix, int col, double[] column) {
		log.debug(">>> Entering setColumn(matrix={},col={},column={})", matrix, col, column);
        for (int i = 0; i < matrix.length; i++) {
            matrix[i][col] = column[i];
        }
		log.debug("<<< Exiting setColumn(matrix={},col={},column={})", matrix, col, column);
    }

    private static double dotProduct(double[] a, double[] b) {
		log.debug(">>> Entering dotProduct(a={},b={})", a, b);
        double sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i] * b[i];
        }
		log.debug("<<< Exiting dotProduct(a={},b={})", a, b);
        return sum;
    }

    private static double[] subtractVectors(double[] a, double[] b) {
		log.debug(">>> Entering subtractVectors(a={},b={})", a, b);
        double[] result = new double[a.length];
        for (int i = 0; i < a.length; i++) {
            result[i] = a[i] - b[i];
        }
		log.debug("<<< Exiting subtractVectors(a={},b={})", a, b);
        return result;
    }

    private static double[] scalarMultiply(double[] v, double scalar) {
		log.debug(">>> Entering scalarMultiply(v={},scalar={})", v, scalar);
        double[] result = new double[v.length];
        for (int i = 0; i < v.length; i++) {
            result[i] = v[i] * scalar;
        }
		log.debug("<<< Exiting scalarMultiply(v={},scalar={})", v, scalar);
        return result;
    }

    private static double norm(double[] v) {
		log.debug(">>> Entering norm(v={})", v);
		log.debug("<<< Exiting norm(v={})", v);
        return Math.sqrt(dotProduct(v, v));
    }

    private static void validateInputMatrix(double[][] matrix) {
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
}
