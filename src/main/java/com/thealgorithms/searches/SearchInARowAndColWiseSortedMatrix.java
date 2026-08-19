package com.thealgorithms.searches;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SearchInARowAndColWiseSortedMatrix {
	private static final Logger log = LoggerFactory.getLogger(SearchInARowAndColWiseSortedMatrix.class);
    /**
     * Search a key in row and column wise sorted matrix
     *
     * @param matrix matrix to be searched
     * @param value  Key being searched for
     * @author Sadiul Hakim : https://github.com/sadiul-hakim
     */
    public int[] search(int[][] matrix, int value) {
		log.debug(">>> Entering search(matrix={},value={})", matrix, value);
        int n = matrix.length;
        // This variable iterates over rows
        int i = 0;
        // This variable iterates over columns
        int j = n - 1;
        int[] result = {-1, -1};
        while (i < n && j >= 0) {
            if (matrix[i][j] == value) {
                result[0] = i;
                result[1] = j;
                return result;
            }
            if (value > matrix[i][j]) {
                i++;
            } else {
                j--;
            }
        }
		log.debug("<<< Exiting search(matrix={},value={})", matrix, value);
        return result;
    }
}
