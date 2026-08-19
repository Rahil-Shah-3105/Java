package com.thealgorithms.matrix;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 * Given a matrix of size n x n We have to rotate this matrix by 90 Degree Here
 * is the algorithm for this problem .
 */
final class RotateMatrixBy90Degrees {
	private static final Logger log = LoggerFactory.getLogger(RotateMatrixBy90Degrees.class);
    private RotateMatrixBy90Degrees() {
	log.debug(">>> Entering RotateMatrixBy90Degrees()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
		log.debug("main(args={}): t → {}", args, t);
		log.debug("main(args={}): sc → {}", args, sc);

        while (t-- > 0) {
            int n = sc.nextInt();
			log.debug("main(args={}): n → {}", args, n);
            int[][] arr = new int[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    arr[i][j] = sc.nextInt();
                }
            }

            Rotate.rotate(arr);
            printMatrix(arr);
        }
        sc.close();
		log.debug("<<< Exiting main(args={})", args);
    }

    static void printMatrix(int[][] arr) {
		log.debug(">>> Entering printMatrix(arr={})", arr);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println("");
        }
		log.debug("<<< Exiting printMatrix(arr={})", arr);
    }
}

/**
 * Class containing the algo to rotate matrix by 90 degree
 */
final class Rotate {
    private Rotate() {
	log.debug(">>> Entering Rotate()");
    }

    static void rotate(int[][] a) {
		log.debug(">>> Entering rotate(a={})", a);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i > j) {
                    int temp = a[i][j];
                    a[i][j] = a[j][i];
                    a[j][i] = temp;
                }
            }
        }
        int i = 0;
        int k = n - 1;
        while (i < k) {
            for (int j = 0; j < n; j++) {
                int temp = a[i][j];
                a[i][j] = a[k][j];
                a[k][j] = temp;
            }

            i++;
            k--;
        }
		log.debug("<<< Exiting rotate(a={})", a);
    }
}
