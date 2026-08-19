package com.thealgorithms.dynamicprogramming;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BoardPath {
	private static final Logger log = LoggerFactory.getLogger(BoardPath.class);
    private BoardPath() {
	log.debug(">>> Entering BoardPath()");
    }

    /**
     * Recursive solution without memoization
     *
     * @param start - the current position
     * @param end   - the target position
     * @return the number of ways to reach the end from the start
     */
    public static int bpR(int start, int end) {
		log.debug(">>> Entering bpR(start={},end={})", start, end);
        if (start == end) {
            return 1;
        } else if (start > end) {
            return 0;
        }
        int count = 0;
		log.debug("bpR(start={},end={}): count → {}", start, end, count);
        for (int dice = 1; dice <= 6; dice++) {
            count += bpR(start + dice, end);
        }
		log.debug("<<< Exiting bpR(start={},end={})", start, end);
        return count;
    }

    /**
     * Recursive solution with memoization
     *
     * @param curr - the current position
     * @param end  - the target position
     * @param strg - memoization array
     * @return the number of ways to reach the end from the start
     */
    public static int bpRS(int curr, int end, int[] strg) {
		log.debug(">>> Entering bpRS(curr={},end={},strg={})", curr, end, strg);
        if (curr == end) {
            return 1;
        } else if (curr > end) {
            return 0;
        }
        if (strg[curr] != 0) {
            return strg[curr];
        }
        int count = 0;
		log.debug("bpRS(curr={},end={},strg={}): count → {}", curr, end, strg, count);
        for (int dice = 1; dice <= 6; dice++) {
            count += bpRS(curr + dice, end, strg);
        }
        strg[curr] = count;
		log.debug("<<< Exiting bpRS(curr={},end={},strg={})", curr, end, strg);
        return count;
    }

    /**
     * Iterative solution with tabulation
     *
     * @param curr - the current position (always starts from 0)
     * @param end  - the target position
     * @param strg - memoization array
     * @return the number of ways to reach the end from the start
     */
    public static int bpIS(int curr, int end, int[] strg) {
		log.debug(">>> Entering bpIS(curr={},end={},strg={})", curr, end, strg);
        strg[end] = 1;
        for (int i = end - 1; i >= 0; i--) {
            int count = 0;
			log.debug("bpIS(curr={},end={},strg={}): count → {}", curr, end, strg, count);
            for (int dice = 1; dice <= 6 && dice + i <= end; dice++) {
                count += strg[i + dice];
            }
            strg[i] = count;
        }
		log.debug("<<< Exiting bpIS(curr={},end={},strg={})", curr, end, strg);
        return strg[curr];
    }
}
