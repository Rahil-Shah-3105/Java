package com.thealgorithms.maths;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*A magic square of order n is an arrangement of distinct n^2 integers,in a square, such that the n
numbers in all rows, all columns, and both diagonals sum to the same constant. A magic square
contains the integers from 1 to n^2.*/
public final class MagicSquare {
	private static final Logger log = LoggerFactory.getLogger(MagicSquare.class);
    private MagicSquare() {
	log.debug(">>> Entering MagicSquare()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a number: ");
		log.debug("main(args={}): sc → {}", args, sc);
        int num = sc.nextInt();
		log.debug("main(args={}): num → {}", args, num);
        if ((num % 2 == 0) || (num <= 0)) {
            System.out.print("Input number must be odd and >0");
            System.exit(0);
        }

        int[][] magicSquare = new int[num][num];

        int rowNum = num / 2;
		log.debug("main(args={}): rowNum → {}", args, rowNum);
        int colNum = num - 1;
		log.debug("main(args={}): colNum → {}", args, colNum);
        magicSquare[rowNum][colNum] = 1;

        for (int i = 2; i <= num * num; i++) {
            if (magicSquare[(rowNum - 1 + num) % num][(colNum + 1) % num] == 0) {
                rowNum = (rowNum - 1 + num) % num;
                colNum = (colNum + 1) % num;
            } else {
                colNum = (colNum - 1 + num) % num;
            }
            magicSquare[rowNum][colNum] = i;
        }

        // print the square
        for (int i = 0; i < num; i++) {
            for (int j = 0; j < num; j++) {
                if (magicSquare[i][j] < 10) {
                    System.out.print(" ");
                }
                if (magicSquare[i][j] < 100) {
                    System.out.print(" ");
                }
                System.out.print(magicSquare[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
		log.debug("<<< Exiting main(args={})", args);
    }
}
