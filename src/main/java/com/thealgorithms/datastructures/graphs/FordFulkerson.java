package com.thealgorithms.datastructures.graphs;

import java.util.LinkedList;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class implements the Ford-Fulkerson algorithm to compute the maximum flow
 * in a flow network.
 *
 * <p>The algorithm uses breadth-first search (BFS) to find augmenting paths from
 * the source vertex to the sink vertex, updating the flow in the network until
 * no more augmenting paths can be found.</p>
 */
public final class FordFulkerson {
	private static final Logger log = LoggerFactory.getLogger(FordFulkerson.class);
    private static final int INF = Integer.MAX_VALUE;

    private FordFulkerson() {
	log.debug(">>> Entering FordFulkerson()");
    }

    /**
     * Computes the maximum flow in a flow network using the Ford-Fulkerson algorithm.
     *
     * @param vertexCount the number of vertices in the flow network
     * @param capacity    a 2D array representing the capacity of edges in the network
     * @param flow        a 2D array representing the current flow in the network
     * @param source      the source vertex in the flow network
     * @param sink        the sink vertex in the flow network
     * @return the total maximum flow from the source to the sink
     */
    public static int networkFlow(int vertexCount, int[][] capacity, int[][] flow, int source, int sink) {
		log.debug(">>> Entering networkFlow(vertexCount={},capacity={},flow={},source={},sink={})", vertexCount, capacity, flow, source, sink);
        int totalFlow = 0;

        while (true) {
            int[] parent = new int[vertexCount];
            boolean[] visited = new boolean[vertexCount];
            Queue<Integer> queue = new LinkedList<>();
			log.debug("networkFlow(vertexCount={},capacity={},flow={},source={},sink={}): queue → {}", vertexCount, capacity, flow, source, sink, queue);

            queue.add(source);
            visited[source] = true;
            parent[source] = -1;

            while (!queue.isEmpty() && !visited[sink]) {
                int current = queue.poll();
				log.debug("networkFlow(vertexCount={},capacity={},flow={},source={},sink={}): current → {}", vertexCount, capacity, flow, source, sink, current);

                for (int next = 0; next < vertexCount; next++) {
                    if (!visited[next] && capacity[current][next] - flow[current][next] > 0) {
                        queue.add(next);
                        visited[next] = true;
                        parent[next] = current;
                    }
                }
            }

            if (!visited[sink]) {
                break; // No more augmenting paths
            }

            int pathFlow = INF;
			log.debug("networkFlow(vertexCount={},capacity={},flow={},source={},sink={}): pathFlow → {}", vertexCount, capacity, flow, source, sink, pathFlow);
            for (int v = sink; v != source; v = parent[v]) {
                int u = parent[v];
                pathFlow = Math.min(pathFlow, capacity[u][v] - flow[u][v]);
            }

            for (int v = sink; v != source; v = parent[v]) {
                int u = parent[v];
                flow[u][v] += pathFlow;
                flow[v][u] -= pathFlow;
            }

            totalFlow += pathFlow;
        }

		log.debug("<<< Exiting networkFlow(vertexCount={},capacity={},flow={},source={},sink={})", vertexCount, capacity, flow, source, sink);
        return totalFlow;
    }
}
