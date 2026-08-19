package com.thealgorithms.matrix;

// Problem Statement

import com.thealgorithms.matrix.utils.MatrixUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*
We have given an array of m x n (where m is the number of rows and n is the number of columns).
Print the new matrix in such a way that the new matrix is the mirror image of the original matrix.

The Original matrix is:   |   The Mirror matrix is:
private static final Logger log = LoggerFactory.getLogger(MirrorOfMatrix.class);
1	2	3	              |   3	 2	 1
4	5	6	              |   6	 5	 4
7	8	9	              |   9	 8	 7

@author - Aman (https://github.com/Aman28801)
*/

public final class MirrorOfMatrix {
    private MirrorOfMatrix() {
	log.debug(">>> Entering MirrorOfMatrix()");
    }

    public static double[][] mirrorMatrix(final double[][] originalMatrix) {
		log.debug(">>> Entering mirrorMatrix(originalMatrix={})", originalMatrix);
        MatrixUtil.validateInputMatrix(originalMatrix);

        int numRows = originalMatrix.length;
        int numCols = originalMatrix[0].length;

        double[][] mirroredMatrix = new double[numRows][numCols];

        for (int i = 0; i < numRows; i++) {
            mirroredMatrix[i] = MatrixUtil.reverseRow(originalMatrix[i]);
        }
		log.debug("<<< Exiting mirrorMatrix(originalMatrix={})", originalMatrix);
        return mirroredMatrix;
    }
}
