package com.thealgorithms.graph;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hopcroft–Karp algorithm for maximum bipartite matching.
 *
 * Left part: vertices [0,nLeft-1], Right part: [0,nRight-1].
 * Adjacency list: for each left vertex u, list right vertices v it connects to.
 *
 * Time complexity: O(E * sqrt(V)).
 *
 * @see <a href="https://en.wikipedia.org/wiki/Hopcroft%E2%80%93Karp_algorithm">
 *      Wikipedia: Hopcroft–Karp algorithm</a>
 * @author ptzecher
 */
public class HopcroftKarp {
private static final Logger log = LoggerFactory.getLogger(HopcroftKarp.class);

    private final int nLeft;
    private final List<List<Integer>> adj;

    private final int[] pairU;
    private final int[] pairV;
    private final int[] dist;

    public HopcroftKarp(int nLeft, int nRight, List<List<Integer>> adj) {
		log.debug(">>> Entering HopcroftKarp(nLeft={},nRight={},adj={})", nLeft, nRight, adj);
        this.nLeft = nLeft;
		log.debug("HopcroftKarp(nLeft={},nRight={},adj={}): this.nLeft → {}", nLeft, nRight, adj, this.nLeft);
        this.adj = adj;

        this.pairU = new int[nLeft];
		log.debug("HopcroftKarp(nLeft={},nRight={},adj={}): this.adj → {}", nLeft, nRight, adj, this.adj);
        this.pairV = new int[nRight];
        this.dist = new int[nLeft];
		log.debug("HopcroftKarp(nLeft={},nRight={},adj={}): this.pairU → {}", nLeft, nRight, adj, this.pairU);

        Arrays.fill(pairU, -1);
		log.debug("HopcroftKarp(nLeft={},nRight={},adj={}): this.pairV → {}", nLeft, nRight, adj, this.pairV);
        Arrays.fill(pairV, -1);
		log.debug("<<< Exiting HopcroftKarp(nLeft={},nRight={},adj={})", nLeft, nRight, adj);
    }

    /** Returns the size of the maximum matching. */
    public int maxMatching() {
		log.debug(">>> Entering maxMatching()");
        int matching = 0;
        while (bfs()) {
            for (int u = 0; u < nLeft; u++) {
                if (pairU[u] == -1 && dfs(u)) {
                    matching++;
					log.debug(">>> Entering dfs(u={})", u);
					log.debug("<<< Exiting dfs(u={})", u);
                }
            }
        }
		log.debug("<<< Exiting maxMatching()");
        return matching;
    }

    // BFS to build layers
    private boolean bfs() {
		log.debug(">>> Entering bfs()");
        Queue<Integer> queue = new ArrayDeque<>();
        Arrays.fill(dist, -1);
		log.debug("bfs(): queue → {}", queue);

        for (int u = 0; u < nLeft; u++) {
            if (pairU[u] == -1) {
                dist[u] = 0;
                queue.add(u);
            }
        }

        boolean foundAugPath = false;
		log.debug("bfs(): foundAugPath → {}", foundAugPath);
        while (!queue.isEmpty()) {
            int u = queue.poll();
			log.debug("bfs(): u → {}", u);
            for (int v : adj.get(u)) {
                int matchedLeft = pairV[v];
                if (matchedLeft == -1) {
                    foundAugPath = true;
                } else if (dist[matchedLeft] == -1) {
                    dist[matchedLeft] = dist[u] + 1;
                    queue.add(matchedLeft);
                }
            }
        }
		log.debug("<<< Exiting bfs()");
        return foundAugPath;
    }

    // DFS to find augmenting paths within the BFS layering
    private boolean dfs(int u) {
		log.debug(">>> Entering dfs(u={})", u);
        for (int v : adj.get(u)) {
            int matchedLeft = pairV[v];
            if (matchedLeft == -1 || (dist[matchedLeft] == dist[u] + 1 && dfs(matchedLeft))) {
                pairU[u] = v;
                pairV[v] = u;
                return true;
            }
        }
        dist[u] = -1;
		log.debug("<<< Exiting dfs(u={})", u);
        return false;
    }

    public int[] getLeftMatches() {
		log.debug(">>> Entering getLeftMatches()");
		log.debug("<<< Exiting getLeftMatches()");
        return pairU.clone();
    }

    public int[] getRightMatches() {
		log.debug(">>> Entering getRightMatches()");
		log.debug("<<< Exiting getRightMatches()");
        return pairV.clone();
    }
}
