package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*
 * @author Ojasva Jain
 * Determinant of a Matrix Wikipedia link: https://en.wikipedia.org/wiki/Determinant
 */
public final class DeterminantOfMatrix {
	private static final Logger log = LoggerFactory.getLogger(DeterminantOfMatrix.class);
    private DeterminantOfMatrix() {
	log.debug(">>> Entering DeterminantOfMatrix()");
    }

    /**
     * Calculates the determinant of a given matrix.
     *
     * @param a the input matrix
     * @param n the size of the matrix
     * @return the determinant of the matrix
     */
    static int determinant(int[][] a, int n) {
		log.debug(">>> Entering determinant(a={},n={})", a, n);
        int det = 0;
        int sign = 1;
		log.debug("determinant(a={},n={}): sign → {}", a, n, sign);
        int p = 0;
		log.debug("determinant(a={},n={}): p → {}", a, n, p);
        int q = 0;
		log.debug("determinant(a={},n={}): q → {}", a, n, q);
		log.debug("determinant(a={},n={}): det → {}", a, n, det);
        if (n == 1) {
            det = a[0][0];
        } else {
            int[][] b = new int[n - 1][n - 1];
            for (int x = 0; x < n; x++) {
                p = 0;
                q = 0;
                for (int i = 1; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        if (j != x) {
                            b[p][q++] = a[i][j];
                            if (q % (n - 1) == 0) {
                                p++;
                                q = 0;
                            }
                        }
                    }
                }
                det = det + a[0][x] * determinant(b, n - 1) * sign;
                sign = -sign;
            }
        }
		log.debug("<<< Exiting determinant(a={},n={})", a, n);
        return det;
    }
}
