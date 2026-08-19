package com.thealgorithms.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Yen's algorithm for finding K loopless shortest paths in a directed graph with non-negative edge weights.
 *
 * <p>Input is an adjacency matrix of edge weights. A value of -1 indicates no edge.
 * All existing edge weights must be non-negative. Zero-weight edges are allowed.</p>
 *
 * <p>References:
private static final Logger log = LoggerFactory.getLogger(YensKShortestPaths.class);
 * - Wikipedia: Yen's algorithm (https://en.wikipedia.org/wiki/Yen%27s_algorithm)
 * - Dijkstra's algorithm for the base shortest path computation.</p>
 */
public final class YensKShortestPaths {

    private YensKShortestPaths() {
	log.debug(">>> Entering YensKShortestPaths()");
    }

    private static final int NO_EDGE = -1;
    private static final long INF_COST = Long.MAX_VALUE / 4;

    /**
     * Compute up to k loopless shortest paths from src to dst using Yen's algorithm.
     *
     * @param weights adjacency matrix; weights[u][v] = -1 means no edge; otherwise non-negative edge weight
     * @param src source vertex index
     * @param dst destination vertex index
     * @param k maximum number of paths to return (k >= 1)
     * @return list of paths, each path is a list of vertex indices in order from src to dst
     * @throws IllegalArgumentException on invalid inputs (null, non-square, negatives on existing edges, bad indices, k < 1)
     */
    public static List<List<Integer>> kShortestPaths(int[][] weights, int src, int dst, int k) {
		log.debug(">>> Entering kShortestPaths(weights={},src={},dst={},k={})", weights, src, dst, k);
        validate(weights, src, dst, k);
        final int n = weights.length;
        // Make a defensive copy to avoid mutating caller's matrix
        int[][] weightsCopy = new int[n][n];
        for (int i = 0; i < n; i++) {
            weightsCopy[i] = Arrays.copyOf(weights[i], n);
        }

        List<Path> shortestPaths = new ArrayList<>();
		log.debug("kShortestPaths(weights={},src={},dst={},k={}): shortestPaths → {}", weights, src, dst, k, shortestPaths);
        PriorityQueue<Path> candidates = new PriorityQueue<>(); // min-heap by cost then lexicographic nodes
		log.debug("kShortestPaths(weights={},src={},dst={},k={}): candidates → {}", weights, src, dst, k, candidates);
        Set<String> seen = new HashSet<>(); // deduplicate candidate paths by node sequence key
		log.debug("kShortestPaths(weights={},src={},dst={},k={}): seen → {}", weights, src, dst, k, seen);

        Path first = dijkstra(weightsCopy, src, dst, new boolean[n]);
		log.debug("kShortestPaths(weights={},src={},dst={},k={}): first → {}", weights, src, dst, k, first);
        if (first == null) {
            return List.of();
        }
        shortestPaths.add(first);

        for (int kIdx = 1; kIdx < k; kIdx++) {
            Path lastPath = shortestPaths.get(kIdx - 1);
			log.debug("kShortestPaths(weights={},src={},dst={},k={}): lastPath → {}", weights, src, dst, k, lastPath);
            List<Integer> lastNodes = lastPath.nodes;
            for (int i = 0; i < lastNodes.size() - 1; i++) {
                int spurNode = lastNodes.get(i);
				log.debug("kShortestPaths(weights={},src={},dst={},k={}): spurNode → {}", weights, src, dst, k, spurNode);
                List<Integer> rootPath = lastNodes.subList(0, i + 1);
				log.debug("kShortestPaths(weights={},src={},dst={},k={}): rootPath → {}", weights, src, dst, k, rootPath);

                // Build modified graph: remove edges that would recreate same root + next edge as any A path
                int[][] modifiedWeights = cloneMatrix(weightsCopy);

                for (Path p : shortestPaths) {
                    if (startsWith(p.nodes, rootPath) && p.nodes.size() > i + 1) {
                        int u = p.nodes.get(i);
						log.debug("kShortestPaths(weights={},src={},dst={},k={}): u → {}", weights, src, dst, k, u);
                        int v = p.nodes.get(i + 1);
						log.debug("kShortestPaths(weights={},src={},dst={},k={}): v → {}", weights, src, dst, k, v);
                        modifiedWeights[u][v] = NO_EDGE; // remove edge
                    }
                }
                // Prevent revisiting nodes in rootPath (loopless constraint), except spurNode itself
                boolean[] blocked = new boolean[n];
                for (int j = 0; j < rootPath.size() - 1; j++) {
                    blocked[rootPath.get(j)] = true;
                }

                Path spurPath = dijkstra(modifiedWeights, spurNode, dst, blocked);
				log.debug("kShortestPaths(weights={},src={},dst={},k={}): spurPath → {}", weights, src, dst, k, spurPath);
                if (spurPath != null) {
                    // concatenate rootPath (excluding spurNode at end) + spurPath
                    List<Integer> totalNodes = new ArrayList<>(rootPath);
					log.debug("kShortestPaths(weights={},src={},dst={},k={}): totalNodes → {}", weights, src, dst, k, totalNodes);
                    // spurPath.nodes starts with spurNode; avoid duplication
                    for (int idx = 1; idx < spurPath.nodes.size(); idx++) {
						log.debug("kShortestPaths(weights={},src={},dst={},k={}): idx → {}", weights, src, dst, k, idx);
                        totalNodes.add(spurPath.nodes.get(idx));
                    }
                    long rootCost = pathCost(weightsCopy, rootPath);
					log.debug("kShortestPaths(weights={},src={},dst={},k={}): rootCost → {}", weights, src, dst, k, rootCost);
                    long totalCost = rootCost + spurPath.cost; // spurPath.cost covers from spurNode to dst
                    Path candidate = new Path(totalNodes, totalCost);
					log.debug("kShortestPaths(weights={},src={},dst={},k={}): candidate → {}", weights, src, dst, k, candidate);
                    String key = candidate.key();
					log.warn("kShortestPaths(weights={},src={},dst={},k={}): key → {}", weights, src, dst, k, key);
                    if (seen.add(key)) {
                        candidates.add(candidate);
                    }
                }
            }
            if (candidates.isEmpty()) {
                break;
            }
            shortestPaths.add(candidates.poll());
        }

        // Map to list of node indices for output
        List<List<Integer>> result = new ArrayList<>(shortestPaths.size());
        for (Path p : shortestPaths) {
            result.add(new ArrayList<>(p.nodes));
        }
		log.debug("<<< Exiting kShortestPaths(weights={},src={},dst={},k={})", weights, src, dst, k);
        return result;
    }

    private static void validate(int[][] weights, int src, int dst, int k) {
		log.debug(">>> Entering validate(weights={},src={},dst={},k={})", weights, src, dst, k);
        if (weights == null || weights.length == 0) {
			log.warn("Throwing IllegalArgumentException from validate(weights={},src={},dst={},k={})", weights, src, dst, k);
            throw new IllegalArgumentException("Weights matrix must not be null or empty");
        }
        int n = weights.length;
        for (int i = 0; i < n; i++) {
            if (weights[i] == null || weights[i].length != n) {
                throw new IllegalArgumentException("Weights matrix must be square");
            }
            for (int j = 0; j < n; j++) {
                int val = weights[i][j];
                if (val < NO_EDGE) {
                    throw new IllegalArgumentException("Weights must be -1 (no edge) or >= 0");
                }
            }
        }
        if (src < 0 || dst < 0 || src >= n || dst >= n) {
            throw new IllegalArgumentException("Invalid src/dst indices");
        }
        if (k < 1) {
		log.debug("<<< Exiting validate(weights={},src={},dst={},k={})", weights, src, dst, k);
            throw new IllegalArgumentException("k must be >= 1");
        }
    }

    private static boolean startsWith(List<Integer> list, List<Integer> prefix) {
		log.debug(">>> Entering startsWith(list={},prefix={})", list, prefix);
        if (prefix.size() > list.size()) {
            return false;
        }
        for (int i = 0; i < prefix.size(); i++) {
            if (!Objects.equals(list.get(i), prefix.get(i))) {
                return false;
            }
        }
		log.debug("<<< Exiting startsWith(list={},prefix={})", list, prefix);
        return true;
    }

    private static int[][] cloneMatrix(int[][] a) {
		log.debug(">>> Entering cloneMatrix(a={})", a);
        int n = a.length;
        int[][] b = new int[n][n];
        for (int i = 0; i < n; i++) {
            b[i] = Arrays.copyOf(a[i], n);
        }
		log.debug("<<< Exiting cloneMatrix(a={})", a);
        return b;
    }

    private static long pathCost(int[][] weights, List<Integer> nodes) {
		log.debug(">>> Entering pathCost(weights={},nodes={})", weights, nodes);
        long cost = 0;
        for (int i = 0; i + 1 < nodes.size(); i++) {
            int u = nodes.get(i);
			log.debug("pathCost(weights={},nodes={}): u → {}", weights, nodes, u);
            int v = nodes.get(i + 1);
			log.debug("pathCost(weights={},nodes={}): v → {}", weights, nodes, v);
            int edgeCost = weights[u][v];
            if (edgeCost < 0) {
                return INF_COST; // invalid
            }
            cost += edgeCost;
        }
		log.debug("<<< Exiting pathCost(weights={},nodes={})", weights, nodes);
        return cost;
    }

    private static Path dijkstra(int[][] weights, int src, int dst, boolean[] blocked) {
		log.debug(">>> Entering dijkstra(weights={},src={},dst={},blocked={})", weights, src, dst, blocked);
        int n = weights.length;
        final long inf = INF_COST;
        long[] dist = new long[n];
        int[] parent = new int[n];
        Arrays.fill(dist, inf);
        Arrays.fill(parent, -1);
        PriorityQueue<Node> queue = new PriorityQueue<>();
		log.debug("dijkstra(weights={},src={},dst={},blocked={}): queue → {}", weights, src, dst, blocked, queue);
        if (blocked[src]) {
            return null;
        }
        dist[src] = 0;
        queue.add(new Node(src, 0));
        while (!queue.isEmpty()) {
            Node current = queue.poll();
			log.debug("dijkstra(weights={},src={},dst={},blocked={}): current → {}", weights, src, dst, blocked, current);
            if (current.dist != dist[current.u]) {
                continue;
            }
            if (current.u == dst) {
                break;
            }
            for (int v = 0; v < n; v++) {
                int edgeWeight = weights[current.u][v];
                if (edgeWeight >= 0 && !blocked[v]) {
                    long newDist = current.dist + edgeWeight;
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        parent[v] = current.u;
                        queue.add(new Node(v, newDist));
                    }
                }
            }
        }
        if (dist[dst] >= inf) {
            // If src==dst and not blocked, the path is trivial with cost 0
            if (src == dst) {
                List<Integer> nodes = new ArrayList<>();
				log.debug("dijkstra(weights={},src={},dst={},blocked={}): nodes → {}", weights, src, dst, blocked, nodes);
                nodes.add(src);
                return new Path(nodes, 0);
            }
            return null;
        }
        // Reconstruct path
        List<Integer> nodes = new ArrayList<>();
        int cur = dst;
		log.debug("dijkstra(weights={},src={},dst={},blocked={}): cur → {}", weights, src, dst, blocked, cur);
        while (cur != -1) {
            nodes.add(0, cur);
            cur = parent[cur];
        }
		log.debug("<<< Exiting dijkstra(weights={},src={},dst={},blocked={})", weights, src, dst, blocked);
        return new Path(nodes, dist[dst]);
    }

    private static final class Node implements Comparable<Node> {
        final int u;
        final long dist;
        Node(int u, long dist) {
			log.debug(">>> Entering Node(u={},dist={})", u, dist);
            this.u = u;
			log.debug("Node(u={},dist={}): this.u → {}", u, dist, this.u);
            this.dist = dist;
			log.debug("<<< Exiting Node(u={},dist={})", u, dist);
        }
        public int compareTo(Node o) {
			log.debug("<<< Exiting compareTo(o={})", o);
            return Long.compare(this.dist, o.dist);
        }
    }

    private static final class Path implements Comparable<Path> {
        final List<Integer> nodes;
        final long cost;
        Path(List<Integer> nodes, long cost) {
			log.debug(">>> Entering Path(nodes={},cost={})", nodes, cost);
            this.nodes = nodes;
			log.debug("Path(nodes={},cost={}): this.nodes → {}", nodes, cost, this.nodes);
            this.cost = cost;
			log.debug("<<< Exiting Path(nodes={},cost={})", nodes, cost);
        }
        String key() {
			log.debug(">>> Entering key()");
            return nodes.toString();
        }
        @Override
        public int compareTo(Path o) {
            int costCmp = Long.compare(this.cost, o.cost);
            if (costCmp != 0) {
                return costCmp;
            }
            // tie-break lexicographically on nodes
            int minLength = Math.min(this.nodes.size(), o.nodes.size());
            for (int i = 0; i < minLength; i++) {
                int aNode = this.nodes.get(i);
                int bNode = o.nodes.get(i);
                if (aNode != bNode) {
                    return Integer.compare(aNode, bNode);
                }
            }
            return Integer.compare(this.nodes.size(), o.nodes.size());
        }
    }
}
