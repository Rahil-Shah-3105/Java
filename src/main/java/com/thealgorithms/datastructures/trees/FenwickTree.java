package com.thealgorithms.datastructures.trees;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FenwickTree {
private static final Logger log = LoggerFactory.getLogger(FenwickTree.class);

    private int n;
    private int[] fenTree;

    /* Constructor which takes the size of the array as a parameter */
    public FenwickTree(int n) {
		log.debug(">>> Entering FenwickTree(n={})", n);
        this.n = n;
		log.debug("FenwickTree(n={}): this.n → {}", n, this.n);
        this.fenTree = new int[n + 1];
		log.debug("<<< Exiting FenwickTree(n={})", n);
    }

    /* A function which will add the element val at index i*/
    public void update(int i, int val) {
		log.debug(">>> Entering update(i={},val={})", i, val);
        // As index starts from 0, increment the index by 1
        i += 1;
        while (i <= n) {
            fenTree[i] += val;
            i += i & (-i);
        }
		log.debug("<<< Exiting update(i={},val={})", i, val);
    }

    /* A function which will return the cumulative sum from index 1 to index i*/
    public int query(int i) {
		log.debug(">>> Entering query(i={})", i);
        // As index starts from 0, increment the index by 1
        i += 1;
        int cumSum = 0;
        while (i > 0) {
            cumSum += fenTree[i];
            i -= i & (-i);
        }
		log.debug("<<< Exiting query(i={})", i);
        return cumSum;
    }
}
