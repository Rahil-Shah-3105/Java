package com.thealgorithms.searches;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The Union-Find data structure, also known as Disjoint Set Union (DSU),
 * is a data structure that tracks a set of elements partitioned into
 * disjoint (non-overlapping) subsets. It supports two main operations:
 *
 * 1. **Find**: Determine which subset a particular element is in.
 * 2. **Union**: Join two subsets into a single subset.
 *
 * This implementation uses path compression in the `find` operation
 * and union by rank in the `union` operation for efficiency.
 */
public class UnionFind {
private static final Logger log = LoggerFactory.getLogger(UnionFind.class);

    private final int[] p; // Parent array
    private final int[] r; // Rank array

    /**
     * Initializes a Union-Find data structure with n elements.
     * Each element is its own parent initially.
     *
     * @param n the number of elements
     */
    public UnionFind(int n) {
		log.debug(">>> Entering UnionFind(n={})", n);
        p = new int[n];
        r = new int[n];

        for (int i = 0; i < n; i++) {
            p[i] = i;
        }
		log.debug("<<< Exiting UnionFind(n={})", n);
    }

    /**
     * Finds the root of the set containing the element i.
     * Uses path compression to flatten the structure.
     *
     * @param i the element to find
     * @return the root of the set
     */
    public int find(int i) {
		log.debug(">>> Entering find(i={})", i);
        int parent = p[i];

        if (i == parent) {
            return i;
        }

        // Path compression
        final int result = find(parent);
		log.debug("find(i={}): result → {}", i, result);
        p[i] = result;
		log.debug("<<< Exiting find(i={})", i);
        return result;
    }

    /**
     * Unites the sets containing elements x and y.
     * Uses union by rank to attach the smaller tree under the larger tree.
     *
     * @param x the first element
     * @param y the second element
     */
    public void union(int x, int y) {
		log.debug(">>> Entering union(x={},y={})", x, y);
        int r0 = find(x);
        int r1 = find(y);
		log.debug("union(x={},y={}): r1 → {}", x, y, r1);
		log.debug("union(x={},y={}): r0 → {}", x, y, r0);

        if (r1 == r0) {
            return;
        }

        // Union by rank
        if (r[r0] > r[r1]) {
            p[r1] = r0;
        } else if (r[r1] > r[r0]) {
            p[r0] = r1;
        } else {
            p[r1] = r0;
            r[r0]++;
        }
		log.debug("<<< Exiting union(x={},y={})", x, y);
    }

    /**
     * Counts the number of disjoint sets.
     *
     * @return the number of disjoint sets
     */
    public int count() {
		log.debug(">>> Entering count()");
        List<Integer> parents = new ArrayList<>();
        for (int i = 0; i < p.length; i++) {
			log.debug("count(): parents → {}", parents);
            int root = find(i);
			log.warn("count(): root → {}", root);
            if (!parents.contains(root)) {
                parents.add(root);
            }
        }
		log.debug("<<< Exiting count()");
        return parents.size();
    }

    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
		log.debug("<<< Exiting toString()");
        return "p " + Arrays.toString(p) + " r " + Arrays.toString(r) + "\n";
    }
}
