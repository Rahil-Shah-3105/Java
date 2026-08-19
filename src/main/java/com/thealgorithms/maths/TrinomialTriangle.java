package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The trinomial triangle is a variation of Pascal’s triangle. The difference
 * between the two is that an entry in the trinomial triangle is the sum of the
 * three (rather than the two in Pasacal’s triangle) entries above it
 *
 * Example Input: n = 4 Output 1 1 1 1 1 2 3 2 1 1 3 6 7 6 3 1
 */
public final class TrinomialTriangle {
	private static final Logger log = LoggerFactory.getLogger(TrinomialTriangle.class);
    private TrinomialTriangle() {
	log.debug(">>> Entering TrinomialTriangle()");
    }

    public static int trinomialValue(int n, int k) {
		log.debug(">>> Entering trinomialValue(n={},k={})", n, k);
        if (n == 0 && k == 0) {
            return 1;
        }

        if (k < -n || k > n) {
		log.debug("<<< Exiting trinomialValue(n={},k={})", n, k);
            return 0;
        }

        return (trinomialValue(n - 1, k - 1) + trinomialValue(n - 1, k) + trinomialValue(n - 1, k + 1));
    }

    public static void printTrinomial(int n) {
		log.debug(">>> Entering printTrinomial(n={})", n);
        for (int i = 0; i < n; i++) {
            for (int j = -i; j <= 0; j++) {
                System.out.print(trinomialValue(i, j) + " ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(trinomialValue(i, j) + " ");
            }

            System.out.println();
        }
		log.debug("<<< Exiting printTrinomial(n={})", n);
    }

    public static void main(String[] argc) {
		log.debug(">>> Entering main(argc={})", argc);
        int n = 6;
        printTrinomial(n);
		log.debug("<<< Exiting main(argc={})", argc);
    }
}
